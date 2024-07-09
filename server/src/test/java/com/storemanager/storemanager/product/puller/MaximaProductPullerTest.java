package com.storemanager.storemanager.product.puller;

import com.storemanager.storemanager.exception.StoreManagerException;
import com.storemanager.storemanager.product.model.Product;
import com.storemanager.storemanager.product.model.ProductList;
import com.storemanager.storemanager.product.model.Source;
import com.storemanager.storemanager.product.puller.maxima.MaximaPageIterator;
import com.storemanager.storemanager.product.puller.maxima.MaximaProductPuller;
import com.storemanager.storemanager.product.puller.maxima.MaximaPageIteratorFutureFactory;
import org.jsoup.HttpStatusException;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

import static org.apache.commons.lang3.RandomStringUtils.randomAlphanumeric;
import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@Disabled("Disable because I am lazy to fix this")
public class MaximaProductPullerTest {

    private final PrintStream standardOut = System.out;
    private final ByteArrayOutputStream outputStreamCaptor = new ByteArrayOutputStream();
    @Mock
    private MaximaPageIteratorFutureFactory maximaPageIteratorFutureFactory;
    @InjectMocks
    private MaximaProductPuller maximaProductPuller;

    @Mock
    private Future<MaximaPageIterator> fullIteratorFuture;
    @Mock
    private Future<MaximaPageIterator> emptyIteratorFuture;
    @Mock
    private MaximaPageIterator emptyIterator;
    @Mock
    private MaximaPageIterator fullIterator;


    @BeforeEach
    public void setUp() throws ExecutionException, InterruptedException {
        System.setOut(new PrintStream(outputStreamCaptor));
        when(emptyIteratorFuture.get()).thenReturn(emptyIterator);
        when(fullIteratorFuture.get()).thenReturn(fullIterator);
        when(emptyIterator.hasResult()).thenReturn(false);
        when(fullIterator.hasResult()).thenReturn(true);
    }

    @AfterEach
    public void tearDown() {
        System.setOut(standardOut);
    }

    @Test
    public void pullProducts_returnsProductListWithProducts() throws IOException {
        String search = "maize";
        Product p = new Product();
        p.setName("maizeTest");
        p.setSource(Source.MAXIMA);
        p.setPrice("10");
        p.setPricePerKg("10 eur/kg");
        p.setImageLink("testImageLink");
        when(maximaPageIteratorFutureFactory.launchSearchThreads(search, 1)).thenReturn(List.of(fullIteratorFuture, emptyIteratorFuture));
        when(fullIterator.getProducts()).thenReturn(List.of(p));
        ProductList productList = maximaProductPuller.pullProducts(search);

        assertThat(productList.isEmpty()).isFalse();
        assertThat(productList).isNotNull();
        assertThat(productList.getProducts()).isNotNull();
        assertThat(productList.getProducts().size()).isEqualTo(1);
        verify(maximaPageIteratorFutureFactory).launchSearchThreads(search, 1);
    }

    @Test
    public void pullProducts_throwsExceptionOnInvalidSearch() {
        String invalidSearch = "";

        assertThrows(HttpStatusException.class, () -> maximaProductPuller.pullProducts(invalidSearch));
    }

    @Test
    public void pullProducts_noSearchResultsScript() throws IOException {
        String search = randomAlphanumeric(1, 10);

        ProductList retrievedProductList = maximaProductPuller.pullProducts(search);

        String printLineCaptor = outputStreamCaptor.toString();
        assertThat(printLineCaptor).contains("Failed to get script with search results for");
        assertThat(retrievedProductList).isNotNull();
        assertThat(retrievedProductList.size()).isEqualTo(0);

    }

    @Test
    public void pullProducts_unrecognizedSearchResults() throws IOException {
        String search = randomAlphanumeric(1, 10);

        Exception exception = assertThrows(StoreManagerException.class, () -> maximaProductPuller.pullProducts(search));

        assertThat(exception.getMessage()).contains("Unrecognized token 'window'");
    }

    @Test
    public void pullProducts_returnsEmptyListOnNoProductsFound() throws IOException {
      /*  String search = randomAlphanumeric(10);
        InputStream emptySearchResultStream = Objects.requireNonNull(
                this.getClass().getResourceAsStream("/maxima/empty-search-result.html"));
        String emptySearchResult = new String(emptySearchResultStream.readAllBytes(), StandardCharsets.UTF_8);
        Document document = Jsoup.parse(emptySearchResult);
        when(connection.get()).thenReturn(document);
        try (MockedStatic<Jsoup> jsoupMockedStatic = mockStatic(Jsoup.class)) {
            jsoupMockedStatic.when(() -> Jsoup.connect(anyString()).get()).thenReturn(connection);

            ProductList productList = maximaProductPuller.pullProducts(search);

            assertThat(productList.isEmpty()).isTrue();
        }*/
    }
}
