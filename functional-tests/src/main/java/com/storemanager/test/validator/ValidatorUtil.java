package com.storemanager.test.validator;

import com.storemanager.storemanager.product.model.Product;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.Assert.assertEquals;


public class ValidatorUtil {

    public static Map<String, Integer> createIdIndexMap(List<Product> products, List<Map<String, String>> expectedValues) {
        Map<String, Integer> idIndexMap = new HashMap<>();
        expectedValues.forEach(map -> getProductIndex(map.get("id"), idIndexMap, products));
        assertEquals(idIndexMap.size(), products.size());
        return idIndexMap;
    }

    private static void getProductIndex(String idFromExpected, Map<String, Integer> idIndexMap, List<Product> products) {
        for (int i = 0; i < products.size(); i++) {
            Product product = products.get(i);
            String productId = product.getId();
            if (idFromExpected.equals(productId)) {
                idIndexMap.put(productId, i);
            }
        }
    }
}
