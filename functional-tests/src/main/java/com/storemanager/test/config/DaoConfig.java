package com.storemanager.test.config;

import com.storemanager.test.dao.ProductTagDao;
import com.storemanager.test.dao.ShoppingListDao;
import com.storemanager.test.dao.UserDao;
import com.storemanager.test.dao.UserGroupDao;
import org.hibernate.SessionFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DaoConfig {

    @Bean
    public ShoppingListDao shoppingListDao(SessionFactory sessionFactory) {
        return new ShoppingListDao(sessionFactory);
    }

    @Bean
    public ProductTagDao productTagDao(SessionFactory sessionFactory) {
        return new ProductTagDao(sessionFactory);
    }

    @Bean
    public UserDao userDao(SessionFactory sessionFactory) {
        return new UserDao(sessionFactory);
    }

    @Bean
    public UserGroupDao userGroupDao(SessionFactory sessionFactory) {
        return new UserGroupDao(sessionFactory);
    }

}
