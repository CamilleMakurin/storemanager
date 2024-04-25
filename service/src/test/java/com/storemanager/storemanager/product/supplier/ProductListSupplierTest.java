package com.storemanager.storemanager.product.supplier;

import static org.apache.commons.lang3.RandomStringUtils.randomAlphanumeric;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.io.IOException;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.storemanager.storemanager.product.model.ProductList;
import com.storemanager.storemanager.product.puller.ProductPuller;

@ExtendWith(MockitoExtension.class)
class ProductListSupplierTest {

    @Mock
    ProductPuller productPuller;
    @InjectMocks
    private ProductListSupplier productListSupplier;

    @Test
    void get_returnsValidProductList() throws IOException {
        String testSearchString = randomAlphanumeric(5, 10);
        ProductList expectedProductList = new ProductList();
        when(productPuller.pullProducts(testSearchString)).thenReturn(expectedProductList);
        productListSupplier = new ProductListSupplier(productPuller, testSearchString);

        ProductList actualProductList = productListSupplier.get();

        verify(productPuller, times(1)).pullProducts(testSearchString);
        assertThat(actualProductList).isEqualTo(expectedProductList);
    }
}

