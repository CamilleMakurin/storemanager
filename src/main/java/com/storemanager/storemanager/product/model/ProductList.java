package com.storemanager.storemanager.product.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;
import lombok.ToString;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

@ToString
@Data
public class ProductList {

    private List<Product> products = new ArrayList<>();
    //private LocalDateTime created;

    /*public ProductList() {
        this.created = LocalDateTime.now();
    }*/

    public ProductList(){

    }

    public ProductList(List<Product> products) {
       // this.created = LocalDateTime.now();
        this.products = products;
    }

    @JsonIgnore
    public void addProducts(ProductList productList) {
        this.products.addAll(productList.getProducts());
    }

    @JsonIgnore
    public boolean isEmpty() {
        return products.isEmpty();
    }

    @JsonIgnore
    public boolean isNotEmpty() {
        return !isEmpty();
    }

   /* @JsonIgnore
    public boolean isValid() {
        return created.isAfter(LocalDateTime.now().minus(1, ChronoUnit.DAYS));
    }*/

    @JsonIgnore
    public int size(){
        return products.size();
    }
}
