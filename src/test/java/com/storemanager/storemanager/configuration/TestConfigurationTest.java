package com.storemanager.storemanager.configuration;

import com.storemanager.storemanager.product.puller.MockProductPuller;
import com.storemanager.storemanager.product.puller.ProductPuller;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.runner.ApplicationContextRunner;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@ExtendWith(MockitoExtension.class)
class TestConfigurationTest {

    private final ApplicationContextRunner contextRunner = new ApplicationContextRunner()
            .withUserConfiguration(TestConfiguration.class)
            .withPropertyValues("spring.profiles.active=test");

    @Test
    void productPullers_contextIsLoaded_productPullersBeanIsCreated() {
        contextRunner.run(context -> {
            assertThat(context).hasSingleBean(List.class);
            List<ProductPuller> productPullers = context.getBean(List.class);
            assertThat(productPullers).hasSize(3);
            assertThat(productPullers).allMatch(puller -> puller instanceof MockProductPuller);
        });
    }
}

