package com.storemanager.storemanager.configuration;

import com.storemanager.storemanager.mock.MockProductPuller;
import com.storemanager.storemanager.mock.test1.SearchResult1;
import com.storemanager.storemanager.mock.test2.SearchResult2;
import com.storemanager.storemanager.mock.test2.SearchResult3;
import com.storemanager.storemanager.mock.test3.SearchResult4;
import com.storemanager.storemanager.mock.test3.SearchResult5;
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
                        new SearchResult1(), new SearchResult2(), new SearchResult4()
                )));
        productPullers.add(new MockProductPuller(Source.MOCK2, List.of(
                new SearchResult3(), new SearchResult5()
        )));
        return productPullers;
    }
}
