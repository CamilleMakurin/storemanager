package com.storemanager.test.validator;

import com.storemanager.storemanager.product.model.Product;
import com.storemanager.storemanager.shoppinglist.model.ShoppingList;
import com.storemanager.storemanager.shoppinglist.model.ShoppingListStatus;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

import static org.junit.Assert.assertEquals;

public class ShoppingListValidator {

    private final ProductValidator productValidator;

    public ShoppingListValidator(ProductValidator productValidator) {
        this.productValidator = productValidator;
    }

    public void validateShoppingList(ShoppingList shoppingList, List<Map<String, String>> expectedValues){
        assertEquals(ShoppingListStatus.ACTIVE, shoppingList.getStatus());
        List<Product> products = shoppingList.getProducts();
        assertEquals(expectedValues.size(), products.size());
        productValidator.validateProducts(products, expectedValues);
    }

    public void verifyShoppingListArchivedWithStatus(ShoppingList shoppingList, ShoppingListStatus status){
        assertEquals(status, shoppingList.getStatus());
    }
}
