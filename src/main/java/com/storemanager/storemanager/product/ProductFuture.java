package com.storemanager.storemanager.product;

import com.storemanager.storemanager.product.model.Product;
import com.storemanager.storemanager.product.model.ProductList;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

@Getter
@Setter
public class ProductFuture {

    Future<ProductList> future;
    boolean dataExtracted;

    public ProductFuture(Future<ProductList> future) {
        this.future = future;
    }

    public boolean isDone() {
        return future.isDone();
    }

    public ProductList getData() {
        ProductList products = null;
        try {
            System.out.println("calling getData");
            products = future.get();
            this.dataExtracted = true;
        } catch (InterruptedException | ExecutionException e) {
            System.out.println("Failed to extract data from future: " + e.getMessage());
            e.printStackTrace();
        }
        return products;

    }
}
