package com.storemanager.storemanager.product.puller;

import com.storemanager.storemanager.product.model.ProductList;
import com.storemanager.storemanager.product.model.Source;

import java.io.IOException;
import java.util.concurrent.Callable;

public interface ProductPuller extends Callable<ProductList> {

    ProductList pullProducts(String search) throws IOException;

    void setSearch(String search);

    Source getSource();

}
