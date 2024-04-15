package com.storemanager.storemanager.product.puller;

import static org.apache.commons.lang3.RandomStringUtils.randomAlphanumeric;
import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.mockStatic;
import static org.mockito.Mockito.when;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Objects;

import org.jsoup.Connection;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.junit.jupiter.MockitoExtension;

import com.storemanager.storemanager.exception.StoreManagerException;
import com.storemanager.storemanager.product.model.ProductList;

@ExtendWith(MockitoExtension.class)
public class RimiProductPullerTest {
    @Mock
    private Connection connection;

    @InjectMocks
    private RimiProductPuller rimiProductPuller;

    @Test
    void pullProducts_returnsProductListWithProducts() throws IOException {
        String search = "maize";
        InputStream validSearchResultStream = Objects.requireNonNull(this.getClass().getResourceAsStream("/rimi/valid-search-result.html"));
        String validSearchResult = new String(validSearchResultStream.readAllBytes(), StandardCharsets.UTF_8);
        Document document = Jsoup.parse(validSearchResult);
        when(connection.get()).thenReturn(document);
        try (MockedStatic<Jsoup> jsoupMockedStatic = mockStatic(Jsoup.class)) {
            jsoupMockedStatic.when(() -> Jsoup.connect(anyString()).get()).thenReturn(connection);

            ProductList productList = rimiProductPuller.pullProducts(search);

            assertThat(productList.isEmpty()).isFalse();
            assertThat(productList).isNotNull();
            assertThat(productList.getProducts()).isNotNull();
            assertThat(productList.getProducts().size()).isEqualTo(564);
        }
    }

    @Test
    void testPullProducts_returnsEmptyListOnNoProductsFound() throws IOException {
        String search = randomAlphanumeric(1, 10);
        InputStream validSearchResultStream = Objects.requireNonNull(this.getClass().getResourceAsStream("/rimi/empty-search-result.html"));
        String validSearchResult = new String(validSearchResultStream.readAllBytes(), StandardCharsets.UTF_8);
        Document document = Jsoup.parse(validSearchResult);
        when(connection.get()).thenReturn(document);
        try (MockedStatic<Jsoup> jsoupMockedStatic = mockStatic(Jsoup.class)) {
            jsoupMockedStatic.when(() -> Jsoup.connect(anyString()).get()).thenReturn(connection);

            ProductList productList = rimiProductPuller.pullProducts(search);

            assertThat(productList).isNotNull();
            assertThat(productList.getProducts()).isEmpty();
        }
    }

    @Test
    void pullProducts_invalidReplyDocument() throws IOException {
        String search = randomAlphanumeric(1, 10);
        Document document = Jsoup.parse("<html><script>window.b_productList = []</script></html>"); // Simulate an empty document
        when(connection.get()).thenReturn(document);
        try (MockedStatic<Jsoup> jsoupMockedStatic = mockStatic(Jsoup.class)) {
            jsoupMockedStatic.when(() -> Jsoup.connect(anyString()).get()).thenReturn(connection);

            Exception exception = assertThrows(StoreManagerException.class, () -> rimiProductPuller.pullProducts(search));

            assertThat(exception.getMessage()).contains(
                    "Failed to pull products from RIMI: Failed to get number of pages of search results for RIMI puller");
        }
    }

    @Test
    public void pullProducts_throwsExceptionOnInvalidSearch() {
        String invalidSearch = "";

        Exception exception = assertThrows(StoreManagerException.class, () -> rimiProductPuller.pullProducts(invalidSearch));

        assertThat(exception.getMessage()).contains("Failed to pull products from RIMI: Empty Search String");
    }
}
