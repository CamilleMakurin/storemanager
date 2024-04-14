package com.storemanager.storemanager.configuration;

import com.storemanager.storemanager.product.puller.MockProductPuller;
import com.storemanager.storemanager.product.puller.ProductPuller;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import java.util.ArrayList;
import java.util.List;

@Configuration
@Profile("test")
public class TestConfiguration {

    @Bean
    public List<ProductPuller> productPullers() {
        System.out.println("Creating MOCK product puller list");
        List<ProductPuller> productPullers = new ArrayList<>();
        productPullers.add(new MockProductPuller());
        productPullers.add(new MockProductPuller());
        productPullers.add(new MockProductPuller());
        return productPullers;
    }
}
