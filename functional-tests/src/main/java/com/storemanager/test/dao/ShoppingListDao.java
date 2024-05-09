package com.storemanager.test.dao;

import com.storemanager.storemanager.shoppinglist.model.ShoppingList;
import org.hibernate.SessionFactory;

public class ShoppingListDao {

    private final SessionFactory sessionFactory;

    public ShoppingListDao(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }
    
    public ShoppingList get(){
        return null;
    }
    
}
