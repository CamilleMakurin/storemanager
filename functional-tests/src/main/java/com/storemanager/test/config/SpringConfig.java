package com.storemanager.test.config;

import com.storemanager.test.client.HttpClient;
import com.storemanager.test.client.StoreManagerApiAccessor;
import com.storemanager.test.steps.TestContext;
import com.storemanager.test.validator.ShoppingListValidator;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class SpringConfig {

    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }

    @Bean
    public HttpClient httpClient(RestTemplate restTemplate) {
        return new HttpClient(restTemplate);
    }

    @Bean
    public StoreManagerApiAccessor apiAccessor(HttpClient httpClient) {
        return new StoreManagerApiAccessor(httpClient);
    }

    @Bean
    public TestContext testContext() {
        return new TestContext();
    }
}
