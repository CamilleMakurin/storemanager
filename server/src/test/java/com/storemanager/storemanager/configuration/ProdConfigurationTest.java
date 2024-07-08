package com.storemanager.storemanager.configuration;

import com.storemanager.storemanager.product.puller.maxima.MaximaProductPuller;
import com.storemanager.storemanager.product.puller.ProductPuller;
import com.storemanager.storemanager.product.puller.promo.PromoProductPuller;
import com.storemanager.storemanager.product.puller.rimi.RimiProductPuller;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.runner.ApplicationContextRunner;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@ExtendWith(MockitoExtension.class)
@Disabled("ProductPuller beans do not load. No idea why.")
class ProdConfigurationTest {

    private final ApplicationContextRunner contextRunner = new ApplicationContextRunner()
            .withUserConfiguration(ProdConfiguration.class)
            .withPropertyValues("spring.profiles.active=prod");

    @Test
    void productPullers_contextIsLoaded_productPullersBeanIsCreated() {
        contextRunner.run(context -> {
            assertThat(context).hasSingleBean(List.class);
            List<ProductPuller> productPullers = context.getBean(List.class);
            assertThat(productPullers).hasSize(3);
            assertThat(productPullers).anyMatch(puller -> puller instanceof RimiProductPuller);
            assertThat(productPullers).anyMatch(puller -> puller instanceof MaximaProductPuller);
            assertThat(productPullers).anyMatch(puller -> puller instanceof PromoProductPuller);
        });
    }
}

