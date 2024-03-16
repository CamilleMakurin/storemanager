package com.storemanager.storemanager.shopinglist.model;

import lombok.Data;

@Data
public class ShopingListResponse {

    private ShoppingList shoppingList;

    private String error;

    public ShopingListResponse(ShoppingList shoppingList) {
        this.shoppingList = shoppingList;
    }

    public ShopingListResponse(String error) {
        this.error = error;
    }
}
