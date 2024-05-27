package com.storemanager.test.config;

import com.storemanager.test.validator.ProductTagValidator;
import com.storemanager.test.validator.ProductValidator;
import com.storemanager.test.validator.ShoppingListValidator;
import com.storemanager.test.validator.UserValidator;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ValidatorConfig {

    @Bean
    public ProductTagValidator productTagValidator(ProductValidator productValidator) {
        return new ProductTagValidator(productValidator);
    }

    @Bean
    public ProductValidator productValidator() {
        return new ProductValidator();
    }

    @Bean
    public ShoppingListValidator shoppingListValidator(ProductValidator productValidator) {
        return new ShoppingListValidator(productValidator);
    }

    @Bean
    public UserValidator UserValidator() {
        return new UserValidator();
    }
}
