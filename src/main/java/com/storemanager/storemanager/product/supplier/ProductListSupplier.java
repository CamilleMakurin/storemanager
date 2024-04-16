package com.storemanager.storemanager.product.supplier;

import com.storemanager.storemanager.product.model.ProductList;
import com.storemanager.storemanager.product.puller.ProductPuller;
import lombok.SneakyThrows;

import java.util.function.Supplier;

public class ProductListSupplier implements Supplier<ProductList> {

     private final ProductPuller productPuller;
     private final String searchString;

    public ProductListSupplier(ProductPuller productPuller, String searchString) {
        this.productPuller = productPuller;
        this.searchString = searchString;
    }

    @SneakyThrows
    @Override
    public ProductList get() {
        return productPuller.pullProducts(searchString);
    }
}
