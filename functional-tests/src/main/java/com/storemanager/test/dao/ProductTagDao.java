package com.storemanager.test.dao;

import com.jayway.jsonpath.Criteria;
import com.storemanager.storemanager.exception.StoreManagerException;
import com.storemanager.storemanager.product.model.Product;
import com.storemanager.storemanager.shoppinglist.model.ShoppingList;
import com.storemanager.storemanager.tag.model.ProductTag;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import org.springframework.util.CollectionUtils;

import java.util.List;

public class ProductTagDao {

    private final SessionFactory sessionFactory;

    public ProductTagDao(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public ProductTag getByName(String productTagName) {
        try (Session session = sessionFactory.openSession()) {
            Query<ProductTag> query = session.createQuery("SELECT t FROM ProductTag t where t.tagName = :productTagName ", ProductTag.class);
            query.setParameter("productTagName", productTagName);
            List<ProductTag> list = query.list();
            if (CollectionUtils.isEmpty(list)) {
                throw new StoreManagerException("Failed to find product tag by name: " + productTagName);
            }
            if (list.size() > 1) {
                throw new StoreManagerException("Found more then one product tag by name: " + productTagName);
            }
            return list.get(0);
        } catch (Exception e) {
            throw new StoreManagerException("Failed to load product tag by name: " + productTagName, e);
        }
    }

    public void delete(ProductTag tag) {
        try (Session session = sessionFactory.openSession()) {
            Transaction trx = session.beginTransaction();
            session.remove(tag);
            session.flush();
            trx.commit();
        } catch (Exception e) {
            throw new StoreManagerException("Failed to delete product tag: " + tag.getTagName(), e);
        }
    }
}
