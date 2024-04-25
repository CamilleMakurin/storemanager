package com.storemanager.storemanager.product;

import com.storemanager.storemanager.product.model.ProductList;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

@ExtendWith(MockitoExtension.class)
class ProductFutureTest {

    @Mock
    private Future<ProductList> future;

    @Test
    void isDone_returnsTrue() {
        ProductFuture productFuture = new ProductFuture(future);
        when(future.isDone()).thenReturn(true);

        boolean isDone = productFuture.isDone();

        assertThat(isDone).isTrue();
        verify(future, times(1)).isDone();
    }

    @Test
    void getData_returnsValidProducts() throws ExecutionException, InterruptedException {
        ProductList productList = new ProductList();
        when(future.get()).thenReturn(productList);
        ProductFuture productFuture = new ProductFuture(future);

        ProductList result = productFuture.getData();

        assertThat(result).isEqualTo(productList);
        assertThat(productFuture.isDataExtracted()).isTrue();
    }

    @Test
    void getData_dataIsNotExtracted() throws ExecutionException, InterruptedException {
        when(future.get()).thenThrow(new ExecutionException("Test exception", new RuntimeException()));
        ProductFuture productFuture = new ProductFuture(future);

        ProductList result = productFuture.getData();

        assertThat(result).isNull();
        assertThat(productFuture.isDataExtracted()).isFalse();
    }
}

