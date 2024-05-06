package com.storemanager.storemanager.shoppinglist.model;

import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Data
public class ShoppingListResponse {

    private ShoppingList shoppingList;

    private String error;

    public ShoppingListResponse(ShoppingList shoppingList) {
        this.shoppingList = shoppingList;
    }

    public ShoppingListResponse(String error) {
        this.error = error;
    }
}
