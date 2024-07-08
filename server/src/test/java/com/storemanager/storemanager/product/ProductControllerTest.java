package com.storemanager.storemanager.product;

import static org.apache.commons.lang3.RandomStringUtils.randomAlphanumeric;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.http.HttpStatus.OK;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;

import com.storemanager.storemanager.product.model.Product;
import com.storemanager.storemanager.product.model.ProductList;

@ExtendWith(MockitoExtension.class)
class ProductControllerTest {

    @Mock
    private ProductService service;

    @InjectMocks
    private ProductController controller;

   /* @Test
    void getProducts_returnsOK() {
        String search = randomAlphanumeric(0, 10);
        String source = randomAlphanumeric(0, 10);
        int maxProductsPerSource = 10;
        ProductList productList = new ProductList();
        when(service.startSearch(search, source, maxProductsPerSource)).thenReturn(productList);

        ResponseEntity<ProductResponse> response = controller.getProducts(search, source, maxProductsPerSource);

        assertThat(response.getStatusCode()).isEqualTo(OK);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getProductList()).isEqualTo(productList);
    }*/

    @Test
    void createProduct_returnsOK() {
        Product product = new Product();
        doNothing().when(service).createProduct(product);

        ResponseEntity<ProductResponse> response = controller.createProduct(product);

        assertThat(response.getStatusCode()).isEqualTo(OK);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getProductList()).isNotNull();
    }

    @Test
    void getProduct_returnsOK() {
        String productId = randomAlphanumeric(0, 10);
        Product product = new Product();
        when(service.getProduct(productId)).thenReturn(product);

        ResponseEntity<ProductResponse> response = controller.getProduct(productId);

        assertThat(response.getStatusCode()).isEqualTo(OK);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getProductList().getProducts()).containsExactly(product);
    }
}

