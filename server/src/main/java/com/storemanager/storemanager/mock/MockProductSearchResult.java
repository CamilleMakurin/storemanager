package com.storemanager.storemanager.mock;

import com.storemanager.storemanager.product.model.ProductList;

public interface MockProductSearchResult {

    String getSearchString();

    ProductList getProductList();

}
