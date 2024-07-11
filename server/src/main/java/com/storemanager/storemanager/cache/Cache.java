package com.storemanager.storemanager.cache;

import com.storemanager.storemanager.product.model.CachedProductList;
import com.storemanager.storemanager.product.model.ProductList;
import com.storemanager.storemanager.product.search.SearchCriteria;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;


@Component
public class Cache {

    private long expirationPeriod = 4; //cache expires after 4 HOURS

    private Map<SearchCriteria, CachedProductList> searchCache;

    public Cache() {
        searchCache = new HashMap<>();
    }

    public ProductList getSearchCache(SearchCriteria sc) {
        if (searchCache.containsKey(sc)) {
            CachedProductList cachedProductList = searchCache.get(sc);
            return isNotExpired(cachedProductList) ? cachedProductList.getProductList() : null;
        }
        return null;
    }

    private boolean isNotExpired(CachedProductList cachedProductList) {
        Duration between = Duration.between(cachedProductList.getCachedAt(), LocalDateTime.now());
        return between.toHours() <= expirationPeriod;
    }

    public void addToSearchCache(SearchCriteria sc, ProductList productList) {
        this.searchCache.put(sc, new CachedProductList(productList));
    }

    public void clearCache() {
        searchCache = new HashMap<>();
    }
}
