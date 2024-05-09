package com.storemanager.test.config;

import com.storemanager.test.dao.ShoppingListDao;
import org.hibernate.SessionFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DaoConfig {

    @Bean
    public ShoppingListDao shoppingListDao(SessionFactory sessionFactory){
        return new ShoppingListDao(sessionFactory);
    }
}
