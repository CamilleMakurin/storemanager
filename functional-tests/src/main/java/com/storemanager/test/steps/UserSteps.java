package com.storemanager.test.steps;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.storemanager.storemanager.user.UserResponse;
import com.storemanager.storemanager.user.model.User;
import com.storemanager.test.SpringCucumberTest;
import com.storemanager.test.client.StoreManagerApiAccessor;
import com.storemanager.test.dao.UserDao;
import com.storemanager.test.util.TestUtil;
import com.storemanager.test.validator.UserValidator;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Given;
import org.junit.jupiter.api.Assertions;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.HttpServerErrorException;

import java.util.List;
import java.util.Map;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

public class UserSteps extends SpringCucumberTest {

    private String scenarioName;

    private final StoreManagerApiAccessor apiAccessor;
    private final UserDao userDao;
    private final UserValidator userValidator;

    public UserSteps(StoreManagerApiAccessor apiAccessor, UserDao userDao, UserValidator userValidator) {
        this.apiAccessor = apiAccessor;
        this.userDao = userDao;
        this.userValidator = userValidator;
    }

    @Before
    public void before(Scenario scenario) {
        String scenarioName = scenario.getName();
        TestContext.init(scenarioName);
        this.scenarioName = scenarioName;
    }

    @Given("client sends new user registration request with user name {string} and password {string}")
    public void registerUser(String userName, String password) throws JsonProcessingException {
        ResponseEntity<String> response = apiAccessor.createUser(userName, password);
        TestContext.getContext(scenarioName).addResponse("createUser", response);
        TestContext.getContext(scenarioName).addResponse("createdUserName", userName);
        TestContext.getContext(scenarioName).addResponse("createdUserPassword", password);
    }

    @Given("new user is created and token is sent back to client")
    public void verifyUser() {
        ResponseEntity<String> response = (ResponseEntity<String>) TestContext.getContext(scenarioName).getLastResponse("createUser");
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        String userName = (String) TestContext.getContext(scenarioName).getLastResponse("createdUserName");
        String password = (String) TestContext.getContext(scenarioName).getLastResponse("createdUserPassword");

        User user = userDao.get(userName);
        assertNotNull(user);
        assertEquals(password, user.getPassword());

    }

    @Given("do user clean up")
    public void doUserCleanUp() {
        String userName = (String) TestContext.getContext(scenarioName).getLastResponse("createdUserName");
        User user = userDao.get(userName);
        userDao.delete(user);
    }

    @Given("client requests all users without query")
    public void getUsers() {
        try{
            ResponseEntity<UserResponse> response = apiAccessor.getUsers(TestContext.getContext(scenarioName).getTestToken());
            TestContext.getContext(scenarioName).addResponse("getUsers", response);
        }catch (Exception e){
            TestContext context = TestContext.getContext(scenarioName);
            context.addResponse("getUsersException", e);
        }
    }

    @Given("users are returned")
    public void verifyUsers(DataTable table) {
        List<Map<String, String>> expectedValues = table.asMaps(String.class, String.class);
        ResponseEntity<UserResponse> response = (ResponseEntity<UserResponse>) TestContext.getContext(scenarioName).getLastResponse("getUsers");
        UserResponse body = response.getBody();
        userValidator.validateUsers(body.getUsers(), expectedValues);
    }


    @Given("response status is Server Error and contains message {string}")
    public void verifyErrorIsReceived(String errorMessage) throws JsonProcessingException {
        HttpServerErrorException e = (HttpServerErrorException) TestContext.getContext(scenarioName).getLastResponse("getUsersException");

        Assertions.assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, e.getStatusCode());
        Map<String, String> responseBody = TestUtil.stringToMap(e.getResponseBodyAsString());
        Assertions.assertEquals(errorMessage, responseBody.get("error"));

    }


    @Given("client requests all users with query {string}")
    public void getUsersWithQuery(String query) {
        ResponseEntity<UserResponse> response = apiAccessor.getUsersWithQuery(TestContext.getContext(scenarioName).getTestToken(), query);
        TestContext.getContext(scenarioName).addResponse("getUsers", response);
    }
}
