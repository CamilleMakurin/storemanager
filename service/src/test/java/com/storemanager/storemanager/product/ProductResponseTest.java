package com.storemanager.storemanager.product;

import com.storemanager.storemanager.product.model.Product;
import com.storemanager.storemanager.product.model.ProductList;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.apache.commons.lang3.RandomStringUtils.randomAlphanumeric;
import static org.assertj.core.api.Assertions.assertThat;

import java.util.Collections;

@ExtendWith(MockitoExtension.class)
class ProductResponseTest {

    @Test
    void productResponse_setProductList() {
        ProductList productList = new ProductList();
        productList.setProducts(Collections.singletonList(new Product()));

        ProductResponse response = new ProductResponse(productList);

        assertThat(response.getProductList()).isEqualTo(productList);
        assertThat(response.getError()).isNull();
    }

    @Test
    void productResponse_setError() {
        String errorMessage = randomAlphanumeric(1, 10);

        ProductResponse response = new ProductResponse(errorMessage);

        assertThat(response.getError()).isEqualTo(errorMessage);
        assertThat(response.getProductList()).isNull();
    }
}

