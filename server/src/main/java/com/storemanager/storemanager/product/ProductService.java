package com.storemanager.storemanager.product;

import com.storemanager.storemanager.cache.Cache;
import com.storemanager.storemanager.exception.StoreManagerException;
import com.storemanager.storemanager.product.model.Product;
import com.storemanager.storemanager.product.model.ProductList;
import com.storemanager.storemanager.product.model.Source;
import com.storemanager.storemanager.product.puller.ProductPuller;
import com.storemanager.storemanager.product.search.SearchCriteria;
import com.storemanager.storemanager.product.supplier.ProductListSupplier;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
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
        List<Source> sources = Source.parseSources(source);
        SearchCriteria sc = new SearchCriteria(searchString, sources, maxProductsPerSource);
        ProductList productList = cache.getSearchCache(sc);
        if (productList == null || productList.isEmpty()) {
            productList = executeSearchAsync(searchString, sources, maxProductsPerSource);
            cache.addToSearchCache(sc, productList);
        }
        List<Product> filteredBySource = productList.getProducts()
                .stream()
                .filter(pr -> sources.contains(pr.getSource()))
                .collect(Collectors.toList());
        productList.setProducts(filteredBySource);
        return productList;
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
}
