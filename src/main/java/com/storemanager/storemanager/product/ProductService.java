package com.storemanager.storemanager.product;

import com.storemanager.storemanager.cache.Cache;
import com.storemanager.storemanager.exception.StoreManagerException;
import com.storemanager.storemanager.product.model.Product;
import com.storemanager.storemanager.product.model.ProductList;
import com.storemanager.storemanager.product.model.Source;
import com.storemanager.storemanager.product.puller.ProductPuller;
import com.storemanager.storemanager.product.suplier.ProductListSupplier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.stream.Collectors;

@Service
public class ProductService {

    private final Cache cache;
    private final List<ProductPuller> productPullers;
    private final ProductRepository productRepository;

    public ProductService(Cache cache, List<ProductPuller> productPullers, ProductRepository productRepository) {
        this.cache = cache;
        this.productPullers = productPullers;
        this.productRepository = productRepository;
    }

    @Transactional
    public void createProduct(Product product) {
        Product save = productRepository.save(product);
        System.out.println("the product id: " + save.getId());
    }

    public Product getProduct(String productID) {
        return productRepository.findById(productID)
                .orElseThrow(() -> new StoreManagerException("Failed to find product with ID: " + productID));
    }

    public ProductList search(String searchString, String source, int maxProductsPerSource) {
        List<Source> sources = Source.parseSources(source);

        ProductList productList = cache.getSearchCache(searchString);
        if (productList == null || productList.isEmpty()) {
            logTime("START");
            //productList = executeSearch(searchString, sources, maxProductsPerSource);
            productList = executeSearchAsync(searchString, sources, maxProductsPerSource);
            logTime("FINISH");

            cache.addToSearchCache(searchString, productList);
        }
        List<Product> filteredBySource = productList.getProducts()
                .stream()
                .filter(pr -> sources.contains(pr.getSource()))
                .collect(Collectors.toList());
        productList.setProducts(filteredBySource);
        return productList;
    }

    private void logTime(String position) {
        System.out.println("PULL " + position + " " + LocalTime.now());
    }

    private ProductList executeSearch(String searchString, List<Source> sources, int maxProductsPerSource) {
        ProductList productList = new ProductList();
        for (ProductPuller productPuller : productPullers) {
            try {
                if (sources.contains(productPuller.getSource())) {
                    pullProducts(searchString, maxProductsPerSource, productList, productPuller);
                }
            } catch (IOException e) {
                System.out.println("failed to pull products by  " + productPuller.getClass() + ": " + e.getMessage());
                e.printStackTrace();
            }
        }
        //cache.addProductList(searchString, productList);
        System.out.println("returning product list " + productList);
        cache.addToSearchCache(searchString, productList);
        System.out.println("Finished pulling products from PROMO...");
        return productList;
    }

    private void pullProducts(String searchString, int maxProductsPerSource, ProductList productList, ProductPuller productPuller) throws IOException {
        ProductList products = productPuller.pullProducts(searchString);
        List<Product> filtered = products.getProducts().stream().limit(maxProductsPerSource).collect(Collectors.toList());
        products.setProducts(filtered);
        productList.addProducts(products);
    }

    public ProductList getProducts(String searchString) {
        return cache.getSearchCache(searchString);
    }

    private ProductList executeSearchAsync(String searchString, List<Source> sources, int maxProductsPerSource) {
        ProductList productList = new ProductList();
        List<CompletableFuture<ProductList>> futures = new ArrayList<>();
        for (ProductPuller productPuller : productPullers) {
            if (sources.contains(productPuller.getSource())) {
                futures.add(CompletableFuture.supplyAsync(new ProductListSupplier(productPuller, searchString)));
            }
        }
        futures.forEach(f -> {
            try {
                ProductList products = f.get();
                List<Product> filtered = products.getProducts().stream().limit(maxProductsPerSource).collect(Collectors.toList());
                products.setProducts(filtered);
                productList.addProducts(products);
            } catch (InterruptedException | ExecutionException e) {
                throw new StoreManagerException("Failed to run async product puller", e);
            }
        });
        return productList;
    }





    /*private ProductList executeSearch(String searchString) {
        ExecutorService executorService = Executors.newFixedThreadPool(3);
        List<ProductFuture> futures = new ArrayList<>();
        for (ProductPuller productPuller : productPullers) {
            productPuller.setSearch(searchString);
            futures.add(new ProductFuture(executorService.submit(productPuller)));
        }
        return checkFutures(futures);
    }

    private ProductList checkFutures(List<ProductFuture> futures) {
        ProductList productList = new ProductList();
        int count = 0;
        while (count < 3) {
            for (ProductFuture future : futures) {
                if (future.isDone()) {
                    productList.addProducts(future.getData());
                    futures.remove(future);
                    count++;
                }
            }
        }
        return productList;
    }
    */

     /*  private void executeTagProductSearch(ProductTag pt) {
        {
           List<Product> updatedProducts = pt.getProducts()
                    .stream().
                    map(Product::getName)
                    .map(this::searchProduct).collect(Collectors.toList());
            pt.setProducts(updatedProducts);
        }
    }

    private Product searchProduct(String productName) {
        /*ProductList productList = executeSearch(productName);
        if (productList.isEmpty() || productList.size() > 1) {
            throw new StoreManagerException("Wrong number of products in search for product name: " + productName);
        }
        return productList.getProducts().get(0);
    }*/
}
