package com.storemanager.storemanager.cache;

import com.storemanager.storemanager.product.ProductResponse;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.fail;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR;
import static org.springframework.http.HttpStatus.OK;

@ExtendWith(MockitoExtension.class)
public class CacheControllerTest {
    @Mock
    private Cache cache;

    @InjectMocks
    private CacheController cacheController;

    @Test
    public void clearCache() {
        doNothing().when(cache).clearCache();

        ResponseEntity<ProductResponse> response = cacheController.clearCache();

        assertThat(response.getStatusCode()).isEqualTo(OK);
    }

    @Test
    public void clearCache_failure() {
        doThrow(new RuntimeException("Cache clearing failed")).when(cache).clearCache();

        ResponseEntity<ProductResponse> response = cacheController.clearCache();

        assertThat(response.getStatusCode()).isEqualTo(INTERNAL_SERVER_ERROR);
        // Check if the response body is not null before accessing the error field
        if (response.getBody() != null) {
            assertThat(response.getBody().getError()).isEqualTo("Cache clearing failed");
        } else {
            fail("Response body is null");
        }
    }
}
