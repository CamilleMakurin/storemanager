package com.storemanager.storemanager.product;

import com.storemanager.storemanager.product.model.Product;
import com.storemanager.storemanager.product.model.ProductList;
import lombok.Data;

import java.util.List;

@Data
public class ProductResponse {

    private ProductList productList;
    private String error;

    public ProductResponse(ProductList productList) {
        this.productList = productList;
    }

    public ProductResponse(String error) {
        this.error = error;
    }
}
