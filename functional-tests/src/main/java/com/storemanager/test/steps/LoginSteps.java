package com.storemanager.test.steps;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.storemanager.storemanager.user.model.User;
import com.storemanager.test.SpringCucumberTest;
import com.storemanager.test.client.StoreManagerApiAccessor;
import com.storemanager.test.util.TestUtil;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Given;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.HttpServerErrorException;

import java.util.Map;

import static org.junit.Assert.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class LoginSteps extends SpringCucumberTest {

    private String currentScenarioName;

    private final StoreManagerApiAccessor apiAccessor;
    private final ObjectMapper mapper;


    public LoginSteps(StoreManagerApiAccessor apiAccessor) {
        this.apiAccessor = apiAccessor;
        this.mapper = new ObjectMapper();
    }

    @Before
    public void before(Scenario scenario) {
        String scenarioName = scenario.getName();
        TestContext.init(scenarioName);
        currentScenarioName = scenarioName;
    }

    @Given("user is logged in with username {string} and with password {string}")
    public void login(String userName, String password) throws JsonProcessingException {
        User user = new User(userName, password);
        ResponseEntity<String> response = apiAccessor.login(user);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        String body = response.getBody();
        assertNotNull(body);
        String token = TestUtil.extractToken(body);
        assertNotNull(token);
        TestContext context = TestContext.init(currentScenarioName);
        context.setTestToken(token);
        context.setLoggedInUser(user);
    }

    @Given("user logs in with username {string} and with password {string}")
    public void tryLogin(String userName, String password) throws JsonProcessingException {
        ResponseEntity<String> response = null;
        try{
            User user = new User(userName, password);
            response = apiAccessor.login(user);
            TestContext context = TestContext.getContext(currentScenarioName);
            context.addResponse("login", response);
        }catch (HttpServerErrorException e){
            TestContext context = TestContext.getContext(currentScenarioName);
            context.addResponse("loginException", e);
        }
    }

    @Given("response status is 500 and contains message {string}")
    public void verifyFailedLogin(String errorMessage) throws JsonProcessingException {
        TestContext context = TestContext.getContext(currentScenarioName);
        HttpServerErrorException e = (HttpServerErrorException) context.getLastResponse("loginException");
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, e.getStatusCode());
        Map<String, String> responseBody = TestUtil.stringToMap(e.getResponseBodyAsString());
        assertEquals(errorMessage, responseBody.get("error"));
    }
}
