package com.storemanager.test.dao;

import com.storemanager.storemanager.shoppinglist.model.ShoppingList;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

public class ShoppingListDao {

    private final SessionFactory sessionFactory;

    public ShoppingListDao(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public ShoppingList get(String shoppingListId) {
        Session session = null;
        try {
            session = sessionFactory.openSession();
            return session.get(ShoppingList.class, shoppingListId);
        } catch (Exception e) {
            throw e;
        } finally {
            try {
                session.close();
            }catch (Exception e){
                //ignore;
            }

        }
    }

}
