package com.storemanager.storemanager.product.puller;

import com.storemanager.storemanager.mock.MockProductPuller;
import com.storemanager.storemanager.mock.test1.SearchResult1;
import com.storemanager.storemanager.product.model.Product;
import com.storemanager.storemanager.product.model.ProductList;
import com.storemanager.storemanager.product.model.Source;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.List;

import static com.storemanager.storemanager.product.model.Source.MOCK1;
import static org.assertj.core.api.Assertions.assertThat;

public class MockProductPullerTest {

    @Test
    public void getSource_mock() {
        MockProductPuller mockProductPuller = new MockProductPuller(Source.MOCK1,
                List.of(
                        new SearchResult1()
                ));

        Source source = mockProductPuller.getSource();

        assertThat(source).isEqualTo(MOCK1);
    }

    @Test
    public void pullProducts_returnsCorrectProductListSize() throws IOException {
        MockProductPuller mockProductPuller = new MockProductPuller(Source.MOCK1,
                List.of(
                        new SearchResult1()
                ));

        ProductList productList = mockProductPuller.pullProducts("searchResult1");

        assertThat(productList.size()).isEqualTo(5);
    }

    @Test
    public void pullProducts_returnsProductsWithCorrectProperties() throws IOException {
        MockProductPuller mockProductPuller = new MockProductPuller(Source.MOCK1,
                List.of(
                        new SearchResult1()
                ));

        ProductList productList = mockProductPuller.pullProducts("searchResult1");
        List<Product> products = productList.getProducts();

        for (int i = 1; i < 6; i++) {
            int index = i - 1;
            Product product = products.get(index);
            assertThat(product.getSource()).isEqualTo(MOCK1);
            assertThat(product.getId()).startsWith("10000" + i);
            assertThat(product.getName()).startsWith("Mock product" + i);
            assertThat(product.getPricePerKg()).isEqualTo(i + " eur/kg");
            assertThat(product.getPrice()).isEqualTo(i + " eur");
            assertThat(product.getImageLink()).isEqualTo("https://rimibaltic-res.cloudinary.com/image/upload/b_white,c_limit,dpr_1.0,f_auto,q_auto:low,w_350/d_ecommerce:backend-fallback.png/MAT_270939_KGM_LV");
        }
    }

    @Test
    public void call_valid() throws Exception {
        MockProductPuller mockProductPuller = new MockProductPuller(Source.MOCK1,
                List.of(
                        new SearchResult1()
                ));
        String search = "searchResult1";
        mockProductPuller.setSearch(search);

        ProductList productList = mockProductPuller.call();

        assertThat(productList).isNotNull();
        assertThat(productList.size()).isEqualTo(5);
    }
}
