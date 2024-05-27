package com.storemanager.test.dao;

import com.storemanager.storemanager.exception.StoreManagerException;
import com.storemanager.storemanager.user.model.User;
import com.storemanager.storemanager.user.model.UserGroup;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import java.util.Objects;

public class UserGroupDao {

    private final SessionFactory sessionFactory;

    public UserGroupDao(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public UserGroup get(String groupId) {
        try (Session session = sessionFactory.openSession()) {
            UserGroup userGroup = session.get(UserGroup.class, groupId);
            if (Objects.isNull(userGroup)) {
                throw new StoreManagerException("Failed to find user group: " + groupId);
            }
            return userGroup;
        }
    }

    public void delete(UserGroup userGroup) {
        try (Session session = sessionFactory.openSession()) {
            Transaction trx = session.beginTransaction();
            session.remove(userGroup);
            session.flush();
            trx.commit();
        } catch (Exception e) {
            throw new StoreManagerException("Failed to delete user: " + userGroup.getId(), e);
        }
    }
}
