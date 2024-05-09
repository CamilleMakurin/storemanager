package com.storemanager.storemanager.product.puller;

import com.storemanager.storemanager.product.model.Product;
import com.storemanager.storemanager.product.model.ProductList;
import com.storemanager.storemanager.product.model.Source;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static com.storemanager.storemanager.product.model.Source.MOCK;
import static org.assertj.core.api.Assertions.assertThat;

public class MockProductPullerTest {

    @Test
    public void getSource_mock() {
        MockProductPuller mockProductPuller = new MockProductPuller();

        Source source = mockProductPuller.getSource();

        assertThat(source).isEqualTo(MOCK);
    }

    @Test
    public void pullProducts_returnsCorrectProductListSize() throws IOException {
        MockProductPuller mockProductPuller = new MockProductPuller();

        ProductList productList = mockProductPuller.pullProducts("testSearch");

        assertThat(productList.size()).isEqualTo(5);
    }

    @Test
    public void pullProducts_returnsProductsWithCorrectProperties() throws IOException {
        MockProductPuller mockProductPuller = new MockProductPuller();

        ProductList productList = mockProductPuller.pullProducts("testSearch");

        for (Product product : productList.getProducts()) {
            assertThat(product.getSource()).isEqualTo(MOCK);
            assertThat(product.getId()).startsWith("10000");
            assertThat(product.getName()).startsWith("Mock product");
            assertThat(product.getPricePerKg()).isEqualTo("1 eur/kg");
            assertThat(product.getPrice()).isEqualTo("1 eur");
            assertThat(product.getImageLink()).isEqualTo("https://kitcat.com.sg/wp-content/uploads/2020/06/4.-Mousse.jpg");
        }
    }

    @Test
    public void call_valid() throws Exception {
        MockProductPuller mockProductPuller = new MockProductPuller();
        String search = "testSearch";
        mockProductPuller.setSearch(search);

        ProductList productList = mockProductPuller.call();

        assertThat(productList).isNotNull();
        assertThat(productList.size()).isEqualTo(5);
    }
}
