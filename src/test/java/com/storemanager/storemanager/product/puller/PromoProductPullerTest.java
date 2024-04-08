package com.storemanager.storemanager.product.puller;

import com.storemanager.storemanager.product.model.ProductList;
import com.storemanager.storemanager.product.model.promo.PromoApiResponse;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import java.io.IOException;

import static org.apache.commons.lang3.RandomStringUtils.randomAlphanumeric;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class PromoProductPullerTest {

    @Mock
    private RestTemplate restTemplate;

    @InjectMocks
    private PromoProductPuller promoProductPuller;

    @Test
    public void pullProducts_nonEmptySearchResult() throws IOException {
        String searchString = randomAlphanumeric(3, 10);
//        HttpHeaders headers = new HttpHeaders();
//        headers.add("Languages", "lv");
//        HttpEntity<Void> requestEntity = new HttpEntity<>(headers);
        PromoApiResponse promoApiResponse = new PromoApiResponse(); // Populate this with mock data
        ResponseEntity<PromoApiResponse> responseEntity = ResponseEntity.ok(promoApiResponse);
//        when(restTemplate.exchange(anyString(), eq(GET), any(HttpEntity.class), eq(PromoApiResponse.class))).thenReturn(response);
        when(restTemplate.exchange(any(), any(), any(), eq(PromoApiResponse.class))).thenReturn(responseEntity);

        ProductList productList = promoProductPuller.pullProducts(searchString);

        assertThat(productList).isNotNull();
        assertThat(productList.size()).isGreaterThan(0);
    }

    @Test
    public void pullProducts_emptySearchResult() throws IOException {
        String searchString = randomAlphanumeric(20);

        ProductList productList = promoProductPuller.pullProducts(searchString);

        assertThat(productList.size()).isNotNull();
        assertThat(productList.size()).isEqualTo(0);
    }
}

