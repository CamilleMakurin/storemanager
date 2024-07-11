package com.storemanager.storemanager.product.puller.maxima;

import com.storemanager.storemanager.product.model.Product;
import com.storemanager.storemanager.product.model.ProductList;
import com.storemanager.storemanager.product.model.Source;
import com.storemanager.storemanager.product.puller.ProductPuller;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Future;
import java.util.stream.Collectors;

@Component
@Profile("!ftest")
public class MaximaProductPuller implements ProductPuller {

    private static final int NUMBER_OF_THREADS = 8;
    public static final int FIRST_PAGE_NUMBER = 1;
    private final MaximaPageIteratorFutureFactory futureFactory;
    private final MaximaDocumentAccessor maximaDocumentAccessor;
    private String search;

    public MaximaProductPuller(MaximaPageIteratorFutureFactory futureFactory, MaximaDocumentAccessor maximaDocumentAccessor) {
        this.futureFactory = futureFactory;
        this.maximaDocumentAccessor = maximaDocumentAccessor;
    }

    /**
     * Pull products from Maxima e-store (BARBORA).
     * Since there is no way how to figure out how many result pages there are for a query using single request
     * Puller just requests 8 pages straight away. If out of 8 pages any page returns no result it is considered that
     * there is no such page and pages have exceeded and the search terminates.
     *
     * @param search
     * @return
     * @throws IOException
     */

    @Override
    public ProductList pullProducts(String search) throws IOException {
        System.out.println("Pulling products from MAXIMA...");
        int startPage = FIRST_PAGE_NUMBER;
        boolean hasEmptyIterators = false;
        ProductList productList = new ProductList();
        while (!hasEmptyIterators) {
            hasEmptyIterators = futureFactory.launchSearchThreads(search, startPage)//launch pageIterators in 8 threads
                    .stream()
                    .map(this::getPageIterator) //wait for pageIterator to finish product pulling
                    .collect(Collectors.partitioningBy(MaximaPageIterator::hasResult)) //split iterators into 2 partitions - one where products present and other where no products
                    .entrySet()
                    .stream()
                    .map(e -> mapProducts(e, productList)) //add products from iterator with products to productList
                    .toList() //this ensures that map is executed for all entries
                    .stream()
                    .filter(e -> !e.getKey()) //get entry with iterators with no products
                    .findFirst()
                    .map(Map.Entry::getValue).isPresent(); //if such present - puller is searching non-existing pages and process should finish
            startPage = startPage + NUMBER_OF_THREADS;
        }

        System.out.println("PRODUCT LIST SIzWE: " + productList.getProducts().size());

        productList.setProducts(productList.getProducts().stream()
                .filter(Product::isValid)
                .filter(p -> p.matchesSearch(search))
                .collect(Collectors.toList()));

        System.out.println("Finished pulling products from MAXIMA...");
        return productList;
    }

    private MaximaPageIterator getPageIterator(Future<MaximaPageIterator> future) {
        try {
            return future.get();
        } catch (Exception e) {
            System.out.println("Failed to pull products from MAXIMA: " + e.getMessage());
            return new MaximaPageIterator(maximaDocumentAccessor);
        }
    }

    private Map.Entry<Boolean, List<MaximaPageIterator>> mapProducts(Map.Entry<Boolean, List<MaximaPageIterator>> entry, ProductList productList) {
        if (entry.getKey()) {
            entry.getValue().stream()
                    .map(this::getProducts)
                    .forEach(productList::addProducts);
        }
        return entry;
    }

    private List<Product> getProducts(MaximaPageIterator it) {
        List<Product> p = it.getProducts();
        futureFactory.returnIterator(it);
        return p;
    }

    @Override
    public void setSearch(String search) {
        this.search = search;
    }

    @Override
    public ProductList call() throws Exception {
        return pullProducts(this.search);
    }

    @Override
    public Source getSource() {
        return Source.MAXIMA;
    }
}
