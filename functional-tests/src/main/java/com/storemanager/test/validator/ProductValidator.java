package com.storemanager.test.validator;

import com.storemanager.storemanager.product.model.Product;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

import static org.junit.Assert.assertEquals;

public class ProductValidator {

    public void validateProducts(List<Product> products, List<Map<String, String> >expectedValues) {
        for (int i = 0; i < products.size(); i++) {
            assertProducts(products.get(i), expectedValues.get(i));
        }
    }

    private void assertProducts(Product product, Map<String, String> expectedValues) {
        assertEquals(expectedValues.get("productName"), product.getName());
        assertEquals(expectedValues.get("price"), product.getPrice());
        assertEquals(expectedValues.get("pricePerKg"), product.getPricePerKg());
        assertEquals(expectedValues.get("source"), product.getSource().name());
    }
}
