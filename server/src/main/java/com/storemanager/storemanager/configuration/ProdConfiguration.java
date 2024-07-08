package com.storemanager.storemanager.configuration;

import com.storemanager.storemanager.product.puller.*;
import com.storemanager.storemanager.product.puller.maxima.MaximaProductPuller;
import com.storemanager.storemanager.product.puller.promo.PromoProductPuller;
import com.storemanager.storemanager.product.puller.rimi.RimiProductPuller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import java.util.ArrayList;
import java.util.List;

@Configuration
@Profile("!ftest")
public class ProdConfiguration {

    @Autowired
    private RimiProductPuller rimiProductPuller;
    @Autowired
    private MaximaProductPuller maximaProductPuller;
    @Autowired
    private PromoProductPuller promoProductPuller;

    @Bean
    public List<ProductPuller> productPullers() {
        System.out.println("Creating real product puller list");
        List<ProductPuller> productPullers = new ArrayList<>();
        productPullers.add(rimiProductPuller);
        productPullers.add(maximaProductPuller);
        productPullers.add(promoProductPuller);
        return productPullers;
    }

}
