package com.storemanager.storemanager.cache;

import com.storemanager.storemanager.product.model.ProductList;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;


@Component
public class Cache {

    private Map<String, ProductList> searchCache;

    public Cache() {
        searchCache = new HashMap<>();
    }

    public ProductList getSearchCache(String search) {
        return searchCache.get(search);
    }

    public void addToSearchCache(String searchString, ProductList productList) {
        this.searchCache.put(searchString, productList);
    }

    public void clearCache() {
        searchCache = new HashMap<>();
    }
}
