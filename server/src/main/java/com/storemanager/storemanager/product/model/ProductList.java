package com.storemanager.storemanager.product.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

@ToString
@Data
public class ProductList {

    private List<Product> products = new ArrayList<>();

    public ProductList() {
    }

    public ProductList(List<Product> products) {
        this.products = products;
    }

    @JsonIgnore
    public void addProducts(ProductList productList) {
        this.products.addAll(productList.getProducts());
    }

    public void addProducts(List<Product> productList) {
        this.products.addAll(productList);
    }

    @JsonIgnore
    public boolean isEmpty() {
        return products.isEmpty();
    }

    @JsonIgnore
    public int size() {
        return products.size();
    }
}
