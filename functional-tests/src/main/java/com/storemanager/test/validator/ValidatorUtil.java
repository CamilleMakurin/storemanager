package com.storemanager.test.validator;

import ch.qos.logback.core.testUtil.RandomUtil;
import com.storemanager.storemanager.product.model.Product;
import com.storemanager.storemanager.product.model.Source;
import io.cucumber.datatable.DataTable;

import java.util.*;
import java.util.stream.Collectors;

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

    public static List<Product> getProducts(DataTable table) {
        return table.asMaps(String.class, String.class).stream()
                .map(m -> Product.builder()
                        .id(UUID.randomUUID().toString())
                        .name(m.get("productName"))
                        .price(m.get("price"))
                        .pricePerKg(m.get("pricePerKg"))
                        .source(Source.valueOf(m.get("source")))
                        .imageLink(m.get("imageLink"))
                        .build()
                ).collect(Collectors.toList());
    }

    public static String getProductTagRandomName() {
        Random random = new Random();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 5; i++) {
            sb.append(random.nextInt(9));
        }
        for (int i = 0; i < 5; i++) {
            int randomInt = random.nextInt(26);
            char randomChar = (char) ('a' + randomInt);
            sb.append(randomChar);
        }
        return sb.toString();
    }
}
