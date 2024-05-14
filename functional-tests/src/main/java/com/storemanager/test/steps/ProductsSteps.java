package com.storemanager.test.steps;

import com.storemanager.storemanager.product.ProductResponse;
import com.storemanager.storemanager.shoppinglist.model.ShoppingList;
import com.storemanager.storemanager.shoppinglist.model.ShoppingListResponse;
import com.storemanager.test.SpringCucumberTest;
import com.storemanager.test.client.StoreManagerApiAccessor;
import com.storemanager.test.dao.ShoppingListDao;
import com.storemanager.test.validator.ProductValidator;
import com.storemanager.test.validator.ShoppingListValidator;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Given;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import java.util.List;
import java.util.Map;

public class ProductsSteps extends SpringCucumberTest {

    private String scenarioName;

    private final StoreManagerApiAccessor apiAccessor;
    private final ProductValidator productValidator;

    public ProductsSteps(StoreManagerApiAccessor apiAccessor, ProductValidator productValidator) {
        this.apiAccessor = apiAccessor;
        this.productValidator = productValidator;
    }

    @Before
    public void before(Scenario scenario) {
        String scenarioName = scenario.getName();
        TestContext.init(scenarioName);
        this.scenarioName = scenarioName;
    }

    @Given("user performs product search with search string {string} with sources {string} with limit {string}")
    public void createShoppingList(String searchString, String sources, String limit) {
        ResponseEntity<ProductResponse> response = apiAccessor.searchProducts(TestContext.getContext(scenarioName).getTestToken(), searchString, sources, limit);
        TestContext.getContext(scenarioName).addResponse("productSearch", response);
    }

    @Given("list of products is returned")
    public void verifyProductList(DataTable table) {
        List<Map<String, String>> expectedValues = table.asMaps(String.class, String.class);
        ResponseEntity<ProductResponse> responseEntity = (ResponseEntity<ProductResponse>) TestContext.getContext(scenarioName).getLastResponse("productSearch");
        assertEquals(HttpStatus.OK, responseEntity.getStatusCode());
        ProductResponse response = responseEntity.getBody();
        assertNull(response.getError());
        productValidator.validateProductsFull(response.getProductList().getProducts(), expectedValues);
    }
}
