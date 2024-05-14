package com.storemanager.test.steps;

import com.storemanager.storemanager.shoppinglist.model.ShoppingListStatus;
import com.storemanager.test.SpringCucumberTest;
import com.storemanager.test.client.StoreManagerApiAccessor;
import com.storemanager.storemanager.shoppinglist.model.ShoppingList;
import com.storemanager.storemanager.shoppinglist.model.ShoppingListResponse;
import com.storemanager.test.dao.ShoppingListDao;
import com.storemanager.test.validator.ShoppingListValidator;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Given;

import java.util.List;
import java.util.Map;

import static org.junit.Assert.assertEquals;

public class ShoppingListSteps extends SpringCucumberTest {

    private String scenarioName;

    private final StoreManagerApiAccessor apiAccessor;
    private final ShoppingListValidator shoppingListValidator;
    private final ShoppingListDao shoppingListDao;

    public ShoppingListSteps(StoreManagerApiAccessor apiAccessor, ShoppingListValidator shoppingListValidator, ShoppingListDao shoppingListDao) {
        this.apiAccessor = apiAccessor;
        this.shoppingListValidator = shoppingListValidator;
        this.shoppingListDao = shoppingListDao;
    }

    @Before
    public void before(Scenario scenario) {
        String scenarioName = scenario.getName();
        TestContext.init(scenarioName);
        this.scenarioName = scenarioName;
    }

    @Given("shopping list creation is requested from tags {string}")
    public void createShoppingList(String tags) {
        ShoppingListResponse shoppingListResponse = apiAccessor.createShoppingList(TestContext.getContext(scenarioName).getTestToken(), tags);
        TestContext.getContext(scenarioName).addResponse("createShoppingListResponse", shoppingListResponse);
    }

    @Given("user requests existing shopping list")
    public void getExistingShoppingList() {
        ShoppingListResponse shoppingListResponse = apiAccessor.getShoppingList(TestContext.getContext(scenarioName).getTestToken());
        TestContext.getContext(scenarioName).addResponse("getShoppingListResponse", shoppingListResponse);
    }

    @Given("shopping list with status {string} is returned with products as map")
    public void verifyReturnedShoppingList(String status, DataTable table) {
        List<Map<String, String>> expectedValues = table.asMaps(String.class, String.class);
        ShoppingListResponse shoppingListResponse = (ShoppingListResponse)TestContext.getContext(scenarioName).getLastResponse("getShoppingListResponse");
        ShoppingList shoppingList = shoppingListResponse.getShoppingList();
        shoppingListValidator.validateShoppingList(shoppingList, expectedValues);
    }

    @Given("shopping list with status {string} is created with products as map")
    public void verifyShoppingList(String status, DataTable table) {
        List<Map<String, String>> expectedValues = table.asMaps(String.class, String.class);
        ShoppingListResponse shoppingListResponse = (ShoppingListResponse) TestContext.getContext(scenarioName).getLastResponse("createShoppingListResponse");
        ShoppingList shoppingList = shoppingListResponse.getShoppingList();
        shoppingListValidator.validateShoppingList(shoppingList, expectedValues);
    }

    @Given("user archives shopping list")
    public void archiveShoppingList() {
        ShoppingListResponse shoppingListResponse = (ShoppingListResponse) TestContext.getContext(scenarioName).getLastResponse("createShoppingListResponse");
        ShoppingList shoppingList = shoppingListResponse.getShoppingList();
        String shoppingListId = shoppingList.getId();
        apiAccessor.archiveShoppingList(shoppingListId, TestContext.getContext(scenarioName).getTestToken());
    }

    @Given("shopping list is archived and has status EXECUTED")
    public void verifyListArchivedWithStatusEXECUTED() {
        ShoppingListResponse shoppingListResponse = (ShoppingListResponse) TestContext.getContext(scenarioName).getLastResponse("createShoppingListResponse");
        ShoppingList shoppingList = shoppingListResponse.getShoppingList();
        String shoppingListId = shoppingList.getId();
        ShoppingList fromDb = shoppingListDao.get(shoppingListId);
        shoppingListValidator.verifyShoppingListArchivedWithStatus(fromDb, ShoppingListStatus.EXECUTED);
    }

    @Given("previous shopping list gets archived and has status INACTIVE")
    public void verifyListArchivedWithStatusIANCTIVE(){
        ShoppingListResponse shoppingListResponse = (ShoppingListResponse) TestContext.getContext(scenarioName).getPreviousResponse("createShoppingListResponse");
        ShoppingList shoppingList = shoppingListResponse.getShoppingList();
        String shoppingListId = shoppingList.getId();
        ShoppingList fromDb = shoppingListDao.get(shoppingListId);
        shoppingListValidator.verifyShoppingListArchivedWithStatus(fromDb, ShoppingListStatus.INACTIVE);
    }
}
