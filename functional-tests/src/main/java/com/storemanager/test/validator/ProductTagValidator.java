package com.storemanager.test.validator;

import com.storemanager.storemanager.product.model.Product;
import com.storemanager.storemanager.tag.model.ProductTag;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

import static org.junit.Assert.*;

public class ProductTagValidator {

    private final ProductValidator productValidator;

    public ProductTagValidator(ProductValidator productValidator) {
        this.productValidator = productValidator;
    }

    public void validateProductTagsString(String tagsString, List<Map<String, String>> expectedValues) {
        assertNotNull(tagsString);
        assertNotEquals("", tagsString);
        String[] tagsArrays = tagsString.split(",");
        List<String> tags = Arrays.asList(tagsArrays);
        List<String> expectedTagNames = expectedValues.stream().map(m -> m.get("tagName")).toList();
        System.out.println("expectedTagNames: " + String.join(",", expectedTagNames));
        assertEquals(expectedTagNames.size(), tags.size());
        expectedTagNames.forEach(t -> assertTrue(tags.contains(t)));
    }

    public void validateProductTag(ProductTag tag, String expectedTagName, List<Product> expectedProducts) {
        assertNotNull(tag);
        List<Product> products = tag.getProducts();
        assertNotNull(products);
        assertEquals(expectedProducts.size(), products.size());
        assertEquals(tag.getTagName(), expectedTagName);
        productValidator.validateProducts2(products, expectedProducts);

    }
}
