package com.storemanager.storemanager.product.model.promo;

import lombok.Data;

import java.util.List;

@Data
public class PromoApiResponse {
    private List<ProductPromo> products;
    private List<Object> similarProducts;
    private List<Category> categories;
    private List<Filter> filters;
    private int currentPage;
    private int pageCount;
    private int resultsCount;
}
