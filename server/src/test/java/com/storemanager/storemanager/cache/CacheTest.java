package com.storemanager.storemanager.cache;

import com.storemanager.storemanager.product.model.Product;
import com.storemanager.storemanager.product.model.ProductList;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;

import static org.apache.commons.lang3.RandomStringUtils.randomAlphanumeric;
import static org.assertj.core.api.Assertions.assertThat;

@ExtendWith(MockitoExtension.class)
public class CacheTest {

    private Cache cache;

    @BeforeEach
    public void setUp() {
        cache = new Cache();
    }

    @Test
    public void addToSearchCache() {
        ProductList productList = new ProductList(Arrays.asList(new Product(), new Product()));
        String searchString = randomAlphanumeric(1, 10);

        cache.addToSearchCache(searchString, productList);

        assertThat(cache.getSearchCache(searchString)).isEqualTo(productList);
    }

    @Test
    public void getSearchCache_returnsNullForNonExistentKey() {
        String nonExistentSearchString = randomAlphanumeric(1, 10);

        ProductList result = cache.getSearchCache(nonExistentSearchString);

        assertThat(result).isNull();
    }

    @Test
    public void clearCache() {
        ProductList productList = new ProductList(Arrays.asList(new Product(), new Product()));
        String searchString = randomAlphanumeric(1, 10);
        cache.addToSearchCache(searchString, productList);

        cache.clearCache();

        assertThat(cache.getSearchCache(searchString)).isNull();
    }
}
