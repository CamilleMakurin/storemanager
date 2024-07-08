package com.storemanager.storemanager.product.puller;

import com.storemanager.storemanager.product.model.ProductList;
import com.storemanager.storemanager.product.model.promo.ProductPromo;
import com.storemanager.storemanager.product.model.promo.PromoApiResponse;
import com.storemanager.storemanager.product.puller.promo.PromoProductPuller;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import java.io.IOException;

import static java.util.List.of;
import static org.apache.commons.lang3.RandomStringUtils.randomAlphanumeric;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.when;
import static org.springframework.http.HttpMethod.GET;
import static com.storemanager.storemanager.util_test.PromoUtils.generatePromoProduct;

@ExtendWith(MockitoExtension.class)
public class PromoProductPullerTest {

    @Mock
    private RestTemplate restTemplate;

    @InjectMocks
    private PromoProductPuller promoProductPuller;

    @Test
    public void pullProducts_nonEmptySearchResult() throws IOException {
        String searchString = randomAlphanumeric(3, 10);
        PromoApiResponse promoApiResponse = new PromoApiResponse();
        ProductPromo productPromo = generatePromoProduct();
        productPromo.setName(searchString);
        promoApiResponse.setProducts(of(productPromo));
        ResponseEntity<PromoApiResponse> responseEntity = ResponseEntity.ok(promoApiResponse);
        when(restTemplate.exchange(anyString(), eq(GET), any(HttpEntity.class), eq(PromoApiResponse.class))).thenReturn(responseEntity);

        ProductList productList = promoProductPuller.pullProducts(searchString);

        assertThat(productList).isNotNull();
        assertThat(productList.size()).isGreaterThan(0);
        assertThat(productList.size()).isEqualTo(1);
    }

    @Test
    public void pullProducts_emptySearchResult() throws IOException {
        String searchString = randomAlphanumeric(3, 10);
        PromoApiResponse promoApiResponse = new PromoApiResponse();
        promoApiResponse.setProducts(of());
        ResponseEntity<PromoApiResponse> responseEntity = ResponseEntity.ok(promoApiResponse);
        when(restTemplate.exchange(anyString(), eq(GET), any(HttpEntity.class), eq(PromoApiResponse.class))).thenReturn(responseEntity);

        ProductList productList = promoProductPuller.pullProducts(searchString);

        assertThat(productList.size()).isNotNull();
        assertThat(productList.size()).isEqualTo(0);
    }
}

