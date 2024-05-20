package com.storemanager.test.dao;

import com.storemanager.storemanager.exception.StoreManagerException;
import com.storemanager.storemanager.shoppinglist.model.ShoppingList;
import com.storemanager.storemanager.user.User;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import org.springframework.util.CollectionUtils;

import java.util.List;

public class UserDao {

    private final SessionFactory sessionFactory;

    public UserDao(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public User get(String userName) {
        try (Session session = sessionFactory.openSession()) {
            Query<User> query = session.createQuery("SELECT u FROM User u WHERE u.name = :userName", User.class);
            query.setParameter("userName", userName);
            List<User> userList = query.list();
            if (CollectionUtils.isEmpty(userList)) {
                throw new StoreManagerException("Failed to find user by name: " + userName);
            }
            if (userList.size() > 1) {
                throw new StoreManagerException("Found more then one user by name: " + userName);
            }
            return userList.get(0);
        } catch (Exception e) {
            throw new StoreManagerException("Failed to load user by name: " + userName, e);
        }
    }

    public void delete(User user) {
        try (Session session = sessionFactory.openSession()) {
            Transaction trx = session.beginTransaction();
            session.remove(user);
            session.flush();
            trx.commit();
        } catch (Exception e) {
            throw new StoreManagerException("Failed to delete user: " + user.getName(), e);
        }
    }
}
