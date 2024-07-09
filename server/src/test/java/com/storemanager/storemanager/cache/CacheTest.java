package com.storemanager.storemanager.cache;

import com.storemanager.storemanager.product.model.Product;
import com.storemanager.storemanager.product.model.ProductList;
import com.storemanager.storemanager.product.model.Source;
import com.storemanager.storemanager.product.search.SearchCriteria;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;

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
        SearchCriteria sc = new SearchCriteria(searchString, List.of(Source.MEGO, Source.MAXIMA), 10);
        cache.addToSearchCache(sc, productList);

        assertThat(cache.getSearchCache(sc)).isEqualTo(productList);
    }

    @Test
    public void getSearchCache_returnsNullForNonExistentKey() {
        String nonExistentSearchString = randomAlphanumeric(1, 10);
        SearchCriteria sc = new SearchCriteria(nonExistentSearchString, List.of(Source.MEGO, Source.MAXIMA), 10);
        ProductList result = cache.getSearchCache(sc);
        assertThat(result).isNull();
    }

    @Test
    public void clearCache() {
        ProductList productList = new ProductList(Arrays.asList(new Product(), new Product()));
        String searchString = randomAlphanumeric(1, 10);
        SearchCriteria sc = new SearchCriteria(searchString, List.of(Source.MEGO, Source.MAXIMA), 10);

        cache.addToSearchCache(sc, productList);

        cache.clearCache();

        assertThat(cache.getSearchCache(sc)).isNull();
    }

    @Test
    public void getSearchCache_searchCriteriaWithDifferentSources() {
        ProductList productList = new ProductList(Arrays.asList(new Product(), new Product()));
        String searchString = randomAlphanumeric(1, 10);
        SearchCriteria sc = new SearchCriteria(searchString, List.of(Source.MEGO, Source.MAXIMA), 10);
        cache.addToSearchCache(sc, productList);
        SearchCriteria otherSc = new SearchCriteria(searchString, List.of(Source.MEGO), 10);
        assertThat(cache.getSearchCache(otherSc)).isNull();
    }

    @Test
    public void getSearchCache_searchCriteriaWithDifferentMaxCount() {
        ProductList productList = new ProductList(Arrays.asList(new Product(), new Product()));
        String searchString = randomAlphanumeric(1, 10);
        SearchCriteria sc = new SearchCriteria(searchString, List.of(Source.MEGO, Source.MAXIMA), 10);
        cache.addToSearchCache(sc, productList);
        SearchCriteria otherSc = new SearchCriteria(searchString, List.of(Source.MEGO, Source.MAXIMA), 1);
        assertThat(cache.getSearchCache(otherSc)).isNull();
    }
}
