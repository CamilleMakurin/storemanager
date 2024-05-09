package com.storemanager.test.steps;

import com.storemanager.test.SpringCucumberTest;
import com.storemanager.test.client.StoreManagerApiAccessor;
import com.storemanager.storemanager.product.model.Product;
import com.storemanager.storemanager.shoppinglist.model.ShoppingList;
import com.storemanager.storemanager.shoppinglist.model.ShoppingListResponse;
import com.storemanager.storemanager.shoppinglist.model.ShoppingListStatus;
import com.storemanager.test.validator.ShoppingListValidator;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Given;

import java.util.List;
import java.util.Map;

import static org.junit.Assert.assertEquals;

public class ShoppingListSteps extends SpringCucumberTest {

    private String currentScenarioName;

    private final StoreManagerApiAccessor apiAccessor;
    private final ShoppingListValidator shoppingListValidator;

    public ShoppingListSteps(StoreManagerApiAccessor apiAccessor, ShoppingListValidator shoppingListValidator) {
        this.apiAccessor = apiAccessor;
        this.shoppingListValidator = shoppingListValidator;
    }

    @Before
    public void before(Scenario scenario) {
        String scenarioName = scenario.getName();
        TestContext.init(scenarioName);
        currentScenarioName = scenarioName;
    }

    @Given("shopping list is requested from tags {string}")
    public void createShoppingList(String tags) {
        ShoppingListResponse shoppingListResponse = apiAccessor.createShoppingList(TestContext.getContext(currentScenarioName).getTestToken(), tags);
        TestContext.getContext(currentScenarioName).setResponse(Map.of("createShoppingListResponse", shoppingListResponse));
    }

    @Given("user requests existing shopping list")
    public void getExistingShoppingList() {
        ShoppingListResponse shoppingListResponse = apiAccessor.getShoppingList(TestContext.getContext(currentScenarioName).getTestToken());
        TestContext.getContext(currentScenarioName).setResponse(Map.of("getShoppingListResponse", shoppingListResponse));
    }

    @Given("shopping list with status {string} is returned with products as map")
    public void verifyReturnedShoppingList(String status, DataTable table) {
        List<Map<String, String>> expectedValues = table.asMaps(String.class, String.class);
        Map<String, Object> response = TestContext.getContext(currentScenarioName).getResponse();
        ShoppingListResponse shoppingListResponse = (ShoppingListResponse) response.get("getShoppingListResponse");
        ShoppingList shoppingList = shoppingListResponse.getShoppingList();
        shoppingListValidator.validateShoppingList(shoppingList, expectedValues);
    }

    @Given("shopping list with status {string} is created with products as map")
    public void verifyShoppingList(String status, DataTable table) {
        List<Map<String, String>> expectedValues = table.asMaps(String.class, String.class);
        Map<String, Object> response = TestContext.getContext(currentScenarioName).getResponse();
        ShoppingListResponse shoppingListResponse = (ShoppingListResponse) response.get("createShoppingListResponse");
        ShoppingList shoppingList = shoppingListResponse.getShoppingList();
        shoppingListValidator.validateShoppingList(shoppingList, expectedValues);
    }



}
