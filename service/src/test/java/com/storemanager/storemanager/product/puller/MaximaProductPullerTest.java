package com.storemanager.storemanager.product.puller;

import static org.apache.commons.lang3.RandomStringUtils.randomAlphanumeric;
import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.anyString;
import static org.mockito.Mockito.mockStatic;
import static org.mockito.Mockito.when;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Objects;

import org.jsoup.Connection;
import org.jsoup.HttpStatusException;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.junit.jupiter.MockitoExtension;

import com.storemanager.storemanager.exception.StoreManagerException;
import com.storemanager.storemanager.product.model.ProductList;

@ExtendWith(MockitoExtension.class)
public class MaximaProductPullerTest {

    private final PrintStream standardOut = System.out;
    private final ByteArrayOutputStream outputStreamCaptor = new ByteArrayOutputStream();
    @Mock
    private Connection connection;
    @InjectMocks
    private MaximaProductPuller maximaProductPuller;

    @BeforeEach
    public void setUp() {
        System.setOut(new PrintStream(outputStreamCaptor));
    }

    @AfterEach
    public void tearDown() {
        System.setOut(standardOut);
    }

    @Test
    public void pullProducts_returnsProductListWithProducts() throws IOException {
        String search = "maize";
        InputStream validSearchResultStream = Objects.requireNonNull(
                this.getClass().getResourceAsStream("/maxima/valid-search-result.html"));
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

            ProductList retrievedProductList = maximaProductPuller.pullProducts(search);

            String printLineCaptor = outputStreamCaptor.toString();
            assertThat(printLineCaptor).contains("Failed to get script with search results for");
            assertThat(retrievedProductList).isNotNull();
            assertThat(retrievedProductList.size()).isEqualTo(0);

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
        InputStream emptySearchResultStream = Objects.requireNonNull(
                this.getClass().getResourceAsStream("/maxima/empty-search-result.html"));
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
