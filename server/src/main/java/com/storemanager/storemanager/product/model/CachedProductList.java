package com.storemanager.storemanager.product.model;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class CachedProductList {

    private ProductList productList;
    private LocalDateTime cachedAt;

    public CachedProductList(ProductList productList) {
        this.productList = productList;
        this.cachedAt = LocalDateTime.now();
    }
}
