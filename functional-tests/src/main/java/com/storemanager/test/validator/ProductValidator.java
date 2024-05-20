package com.storemanager.test.validator;

import com.storemanager.storemanager.product.model.Product;

import java.util.List;
import java.util.Map;

import static org.junit.Assert.assertEquals;

public class ProductValidator {

    public void validateProducts(List<Product> products, List<Map<String, String>> expectedValues) {
        assertEquals(expectedValues.size(), products.size());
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

    public void validateProducts2(List<Product> products, List<Product> expecteProducts) {
        expecteProducts.forEach(p -> validateProduct(p, products));

    }

    private void validateProduct(Product p, List<Product> products) {
        products.stream()
                .filter(prod -> prod.getId().equals(p.getId()))
                .forEach(prod -> {
                    assertEquals(prod.getName(), p.getName());
                    assertEquals(prod.getPrice(), p.getPrice());
                    assertEquals(prod.getPricePerKg(), p.getPricePerKg());
                    assertEquals(prod.getSource(), p.getSource());
                    assertEquals(prod.getImageLink(), p.getImageLink());
                });
    }

    public void validateProductsFull(List<Product> products, List<Map<String, String>> expectedValues) {
        assertEquals(expectedValues.size(), products.size());
        Map<String, Integer> idIndexMap = ValidatorUtil.createIdIndexMap(products, expectedValues);

        expectedValues.stream()
                .map(m -> idIndexMap.get(m.get("id")))
                .forEach(index -> assertProductFull(products.get(index), expectedValues.get(index)));
    }


    private void assertProductFull(Product product, Map<String, String> expectedValues) {
        assertEquals(expectedValues.get("id"), product.getId());
        assertEquals(expectedValues.get("productName"), product.getName());
        assertEquals(expectedValues.get("price"), product.getPrice());
        assertEquals(expectedValues.get("pricePerKg"), product.getPricePerKg());
        assertEquals(expectedValues.get("source"), product.getSource().name());
        assertEquals(expectedValues.get("imageLink"), product.getImageLink());
    }
}
