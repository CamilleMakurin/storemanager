package com.storemanager.test.steps;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.storemanager.storemanager.product.model.Product;
import com.storemanager.storemanager.tag.model.ProductTag;
import com.storemanager.storemanager.tag.model.ProductTagDto;
import com.storemanager.test.SpringCucumberTest;
import com.storemanager.test.client.StoreManagerApiAccessor;
import com.storemanager.test.dao.ProductTagDao;
import com.storemanager.test.validator.ProductTagValidator;
import com.storemanager.test.validator.ValidatorUtil;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Given;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Map;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

public class ProductTagSteps extends SpringCucumberTest {

    private String scenarioName;

    private final StoreManagerApiAccessor apiAccessor;
    private final ProductTagValidator productTagValidator;
    private final ProductTagDao productTagDao;

    public ProductTagSteps(StoreManagerApiAccessor apiAccessor, ProductTagValidator productTagValidator, ProductTagDao productTagDao) {
        this.apiAccessor = apiAccessor;
        this.productTagValidator = productTagValidator;
        this.productTagDao = productTagDao;
    }

    @Before
    public void before(Scenario scenario) {
        String scenarioName = scenario.getName();
        TestContext.init(scenarioName);
        this.scenarioName = scenarioName;
    }

    @Given("user requests product tags")
    public void getProductTags() {
        ResponseEntity<String> response = apiAccessor.getProductTags(TestContext.getContext(scenarioName).getTestToken());
        TestContext.getContext(scenarioName).addResponse("getProductTags", response);
    }


    @Given("list of product tags is returned")
    public void verifyProductTags(DataTable table) {
        List<Map<String, String>> expectedValues = table.asMaps(String.class, String.class);
        ResponseEntity<String> responseEntity = (ResponseEntity<String>) TestContext.getContext(scenarioName).getLastResponse("getProductTags");
        assertEquals(HttpStatus.OK, responseEntity.getStatusCode());
        String tags = responseEntity.getBody();
        productTagValidator.validateProductTagsString(tags, expectedValues);
    }

    @Given("user creates tag with random name with products")
    public void createProductTag( DataTable table) throws JsonProcessingException {
        List<Product> productsToCreate = ValidatorUtil.getProducts(table);
        String tagName = ValidatorUtil.getProductTagRandomName();
        ProductTagDto dto = new ProductTagDto();
        dto.setTags(tagName);
        dto.setProducts(productsToCreate);
        ResponseEntity<String> response = apiAccessor.createProductTag(TestContext.getContext(scenarioName).getTestToken(), dto);
        TestContext.getContext(scenarioName).addResponse("createProductTag", response);
        TestContext.getContext(scenarioName).addResponse("expectedProducts", productsToCreate);
        TestContext.getContext(scenarioName).addResponse("expectedProductTagName", tagName);
    }

    @Given("product tag is created")
    public void verifyProductTag() {
        List<Product> expectedProducts = (List<Product>) TestContext.getContext(scenarioName).getLastResponse("expectedProducts");
        String expectedTagName = (String) TestContext.getContext(scenarioName).getLastResponse("expectedProductTagName");
        ResponseEntity<String> responseEntity = (ResponseEntity<String>) TestContext.getContext(scenarioName).getLastResponse("createProductTag");
        assertEquals(HttpStatus.OK, responseEntity.getStatusCode());
        assertEquals("TAG CREATED", responseEntity.getBody());
        ProductTag tag = productTagDao.getByName(expectedTagName);
        productTagValidator.validateProductTag(tag, expectedTagName, expectedProducts);
    }

    @Given("do product tag clean up")
    public void cleanUp() {
        String expectedTagName = (String) TestContext.getContext(scenarioName).getLastResponse("expectedProductTagName");
        ProductTag tag = productTagDao.getByName(expectedTagName);
        productTagDao.delete(tag);
    }
}
