package com.storemanager.storemanager.product.puller;

import com.storemanager.storemanager.exception.StoreManagerException;
import com.storemanager.storemanager.product.model.ProductList;
import org.jsoup.Connection;
import org.jsoup.HttpStatusException;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.junit.jupiter.MockitoExtension;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Objects;

import static org.apache.commons.lang3.RandomStringUtils.randomAlphanumeric;
import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class MaximaProductPullerTest {
    @Mock
    private Connection connection;
    @InjectMocks
    private MaximaProductPuller maximaProductPuller;

    @Test
    public void pullProducts_returnsProductListWithProducts() throws IOException {
        String search = "maize";
        InputStream validSearchResultStream = Objects.requireNonNull(this.getClass().getResourceAsStream("/maxima/valid-search-result.html"));
        String validSearchResult = new String(validSearchResultStream.readAllBytes(), StandardCharsets.UTF_8);
        Document document = Jsoup.parse(validSearchResult);
        when(connection.get()).thenReturn(document);
        try (MockedStatic<Jsoup> jsoupMockedStatic = mockStatic(Jsoup.class)) {
            jsoupMockedStatic.when(() -> Jsoup.connect(anyString()).get()).thenReturn(connection);

            ProductList productList = maximaProductPuller.pullProducts(search);

            assertThat(productList.isEmpty()).isFalse();
            assertThat(productList).isNotNull();
            assertThat(productList.getProducts()).isNotNull();
            assertThat(productList.getProducts().size()).isEqualTo(260);
        }
    }

    @Test
    public void pullProducts_throwsExceptionOnInvalidSearch() {
        String invalidSearch = "";

        assertThrows(HttpStatusException.class, () -> maximaProductPuller.pullProducts(invalidSearch));
    }

    @Test
    public void pullProducts_noSearchResultsScript() throws IOException {
        String search = randomAlphanumeric(1, 10);
        Document document = Jsoup.parse("<html><script></script></html>");
        when(connection.get()).thenReturn(document);
        try (MockedStatic<Jsoup> jsoupMockedStatic = mockStatic(Jsoup.class)) {
            jsoupMockedStatic.when(() -> Jsoup.connect(anyString()).get()).thenReturn(connection);

            Exception exception = assertThrows(StoreManagerException.class, () -> maximaProductPuller.pullProducts(search));

            assertThat(exception.getMessage()).isEqualTo("Failed to pull products from MAXIMA: Failed to get script with search results");
        }
    }

    @Test
    public void pullProducts_unrecognizedSearchResults() throws IOException {
        String search = randomAlphanumeric(1, 10);
        Document document = Jsoup.parse("<html><script>window.b_productList = []</script></html>");
        when(connection.get()).thenReturn(document);
        try (MockedStatic<Jsoup> jsoupMockedStatic = mockStatic(Jsoup.class)) {
            jsoupMockedStatic.when(() -> Jsoup.connect(anyString()).get()).thenReturn(connection);

            Exception exception = assertThrows(StoreManagerException.class, () -> maximaProductPuller.pullProducts(search));

            assertThat(exception.getMessage()).contains("Unrecognized token 'window'");
        }
    }

    @Test
    public void pullProducts_returnsEmptyListOnNoProductsFound() throws IOException {
        String search = randomAlphanumeric(10);
        InputStream emptySearchResultStream = Objects.requireNonNull(this.getClass().getResourceAsStream("/maxima/empty-search-result.html"));
        String emptySearchResult = new String(emptySearchResultStream.readAllBytes(), StandardCharsets.UTF_8);
        Document document = Jsoup.parse(emptySearchResult);
        when(connection.get()).thenReturn(document);
        try (MockedStatic<Jsoup> jsoupMockedStatic = mockStatic(Jsoup.class)) {
            jsoupMockedStatic.when(() -> Jsoup.connect(anyString()).get()).thenReturn(connection);

            ProductList productList = maximaProductPuller.pullProducts(search);

            assertThat(productList.isEmpty()).isTrue();
        }
    }
}
