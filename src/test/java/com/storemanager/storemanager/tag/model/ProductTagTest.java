package com.storemanager.storemanager.tag.model;

import static java.util.List.of;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static com.storemanager.storemanager.util_test.ProductUtils.createMockProduct;
import static com.storemanager.storemanager.util_test.ProductUtils.createMockProductTag;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import com.storemanager.storemanager.exception.StoreManagerException;
import com.storemanager.storemanager.product.model.Product;

@ExtendWith(MockitoExtension.class)
class ProductTagTest {

    private ProductTag productTag;

    @Test
    void getProductToBuy_returnsProductWithLowestPrice() {
        productTag = createMockProductTag();
        Product product1 = createMockProduct();
        Product product2 = createMockProduct();
        Product product3 = createMockProduct();
        product1.setPricePerKg("15");
        product2.setPricePerKg("11");
        product3.setPricePerKg("12.00");
        productTag.setProducts(of(product1, product2, product3));

        Product result = productTag.getProductToBuy();

        assertEquals(product2, result);
    }

    @Test
    void getProductToBuy_throwsExceptionWhenNoProducts() {
        productTag = createMockProductTag();

        assertThatExceptionOfType(StoreManagerException.class)
                .isThrownBy(productTag::getProductToBuy)
                .withMessage("Failed to get the min priced product");
    }
}
