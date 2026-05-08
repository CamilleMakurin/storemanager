package com.storemanager.storemanager.product;

import com.storemanager.storemanager.cache.Cache;
import com.storemanager.storemanager.exception.StoreManagerException;
import com.storemanager.storemanager.product.model.Product;
import com.storemanager.storemanager.product.model.ProductList;
import com.storemanager.storemanager.product.model.Source;
import com.storemanager.storemanager.product.puller.ProductPuller;
import com.storemanager.storemanager.product.search.ParsingResult;
import com.storemanager.storemanager.product.search.SearchCriteria;
import com.storemanager.storemanager.product.search.SearchStringParser;
import com.storemanager.storemanager.product.supplier.ProductListSupplier;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.stream.Collectors;

@Service
public class ProductService {

    private final Cache cache;
    private final List<ProductPuller> productPullers;
    private final ProductRepository productRepository;
    private final SearchStringParser parser;

    public ProductService(Cache cache, List<ProductPuller> productPullers, ProductRepository productRepository, SearchStringParser parser) {
        this.cache = cache;
        this.productPullers = productPullers;
        this.productRepository = productRepository;
        this.parser = parser;
    }

    public void createProduct(Product product) {
        product.setId(UUID.randomUUID().toString());
        Product save = productRepository.save(product);
        System.out.println("the product id: " + save.getId());
    }

    public Product getProduct(String productID) {
        return productRepository.findById(productID)
                .orElseThrow(() -> new StoreManagerException("Failed to find product with ID: " + productID));
    }

    public ProductList search(String searchString, String source, int maxProductsPerSource) {
        if (searchString.isEmpty()) {
            throw new StoreManagerException("Failed to find products: Empty Search String");
        }
        ParsingResult parsingResult = parser.parse(searchString);

        List<Source> sources = Source.parseSources(source);
        List<SearchCriteria> searchCriteriaList = parsingResult.getSearchTokens().stream().map(t -> new SearchCriteria(t, sources, maxProductsPerSource)).toList();

        ProductList productList = executeSearchAsync(searchCriteriaList);
        List<Product> filteredBySource = productList.getProducts()
                .stream()
                .filter(pr -> sources.contains(pr.getSource()))
                .filter(pr->containsNoExclusions(pr, parsingResult))
                .collect(Collectors.toList());
        productList.setProducts(filteredBySource);
        return productList;
    }

    private boolean containsNoExclusions(Product pr, ParsingResult parsingResult) {
        return parsingResult.getExclusions().stream().noneMatch(e->pr.getName().contains(e));
    }

    private ProductList executeSearchAsync(List<SearchCriteria> searchCriteriaList) {
        ProductList result = new ProductList();
        Map<SearchCriteria, List<CompletableFuture<ProductList>>> futuresMap = searchCriteriaList.stream().collect(Collectors.toMap(sc -> sc, this::toFutureList));
        for (Map.Entry<SearchCriteria, List<CompletableFuture<ProductList>>> entry : futuresMap.entrySet()) {
            SearchCriteria sc = entry.getKey();
            List<CompletableFuture<ProductList>> futures = entry.getValue();
            ProductList productList = new ProductList();
            futures.forEach(f -> {
                try {
                    ProductList products = f.get();
                    List<Product> filtered = products.getProducts().stream().limit(sc.getMaxProductsPerSource()).collect(Collectors.toList());
                    products.setProducts(filtered);
                    productList.addProducts(products);
                } catch (InterruptedException | ExecutionException e) {
                    throw new StoreManagerException("Failed to run async product puller", e);
                }
            });
            cache.addToSearchCache(sc, productList);
            result.addProducts(productList.getProducts());
        }
        return result;
    }

    private List<CompletableFuture<ProductList>> toFutureList(SearchCriteria sc) {
        ProductList cachedProductList = cache.getSearchCache(sc);
        if (cachedProductList != null && !cachedProductList.isEmpty()) {
            return List.of(CompletableFuture.completedFuture(cachedProductList));
        }
        List<CompletableFuture<ProductList>> futures = new ArrayList<>();
        for (ProductPuller productPuller : productPullers) {
            if (sc.getSources().contains(productPuller.getSource())) {
                futures.add(CompletableFuture.supplyAsync(new ProductListSupplier(productPuller, sc.getSearchString())));
            }
        }
        return futures;
    }
}
