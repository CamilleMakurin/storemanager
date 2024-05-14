package com.storemanager.storemanager.configuration;

import com.storemanager.storemanager.mock.MockProductPuller;
import com.storemanager.storemanager.mock.SearchResult1;
import com.storemanager.storemanager.product.model.Source;
import com.storemanager.storemanager.product.puller.ProductPuller;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Configuration
@Profile("ftest")
public class TestConfiguration {

    @Bean
    public List<ProductPuller> productPullers() {
        System.out.println("Creating MOCK product puller list");
        List<ProductPuller> productPullers = new ArrayList<>();
        productPullers.add(new MockProductPuller(Source.MOCK1,
                List.of(
                        new SearchResult1()
                )));
        productPullers.add(new MockProductPuller(Source.MOCK2, Collections.emptyList()));
        return productPullers;
    }
}
