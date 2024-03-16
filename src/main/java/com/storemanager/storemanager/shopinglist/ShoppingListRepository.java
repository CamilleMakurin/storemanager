package com.storemanager.storemanager.shopinglist;

import com.storemanager.storemanager.shopinglist.model.ShoppingList;
import org.springframework.stereotype.Component;

@Component
public class ShoppingListRepository {

    private ShoppingList activeShoppingList;

    public ShoppingListRepository( ) {
    }


    public ShoppingList getActiveShoppingList() {
        return activeShoppingList;
    }

    public void setActiveShoppingList(ShoppingList activeShoppingList) {
        this.activeShoppingList = activeShoppingList;
    }
}
