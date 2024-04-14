package com.storemanager.storemanager.configuration;

import com.storemanager.storemanager.product.puller.MaximaProductPuller;
import com.storemanager.storemanager.product.puller.ProductPuller;
import com.storemanager.storemanager.product.puller.PromoProductPuller;
import com.storemanager.storemanager.product.puller.RimiProductPuller;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import java.util.ArrayList;
import java.util.List;

@Configuration
@Profile("prod")
public class ProdConfiguration {

    @Bean
    public List<ProductPuller> productPullers() {
        List<ProductPuller> productPullers = new ArrayList<>();
        productPullers.add(new RimiProductPuller());
        productPullers.add(new MaximaProductPuller());
        productPullers.add(new PromoProductPuller());
        return productPullers;
    }


}
