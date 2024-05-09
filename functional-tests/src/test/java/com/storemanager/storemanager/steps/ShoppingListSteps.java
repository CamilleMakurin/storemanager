package com.storemanager.storemanager.steps;

import com.storemanager.storemanager.client.StoreManagerApiAccessor;
import com.storemanager.storemanager.product.model.Product;
import com.storemanager.storemanager.shoppinglist.model.ShoppingList;
import com.storemanager.storemanager.shoppinglist.model.ShoppingListResponse;
import com.storemanager.storemanager.shoppinglist.model.ShoppingListStatus;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Given;

import java.util.List;
import java.util.Map;

import static org.junit.Assert.assertEquals;

public class ShoppingListSteps {

    private String currentScenarioName;

    @Before
    public void before(Scenario scenario) {
        String scenarioName = scenario.getName();
        TestContext.init(scenarioName);
        currentScenarioName = scenarioName;
    }


    @Given("shopping list is requested from tags {string}")
    public void createShoppingList(String tags) {
        ShoppingListResponse shoppingListResponse = StoreManagerApiAccessor.getInstance().createShoppingList(TestContext.getContext(currentScenarioName).getTestToken(), tags);
        TestContext.getContext(currentScenarioName).setResponse(Map.of("shoppingListResponse", shoppingListResponse));
    }


    @Given("shopping list with status {string} is created with products as map")
    public void verifyShoppingList(String status, DataTable table) {
        List<Map<String, String>> expectedValues = table.asMaps(String.class, String.class);
        Map<String, Object> response = TestContext.getContext(currentScenarioName).getResponse();
        ShoppingListResponse shoppingListResponse = (ShoppingListResponse) response.get("shoppingListResponse");
        ShoppingList shoppingList = shoppingListResponse.getShoppingList();
        assertEquals(ShoppingListStatus.ACTIVE, shoppingList.getStatus());
        List<Product> products = shoppingList.getProducts();
        assertEquals(3, products.size());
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
