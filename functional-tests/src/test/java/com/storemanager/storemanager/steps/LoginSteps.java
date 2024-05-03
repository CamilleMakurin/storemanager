package com.storemanager.storemanager.steps;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.storemanager.storemanager.client.StoreManagerApiAccessor;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Given;

public class LoginSteps {

    private String currentScenarioName;

    @Before
    public void before(Scenario scenario) {
        String scenarioName = scenario.getName();
        TestContext.init(scenarioName);
        currentScenarioName = scenarioName;
    }


    @Given("user is logged in with username {string} and with password {string}")
    public void login(String userName, String password) throws JsonProcessingException {
        String token = StoreManagerApiAccessor.getInstance().login(userName, password);
        TestContext context = TestContext.init(currentScenarioName);
        context.setTestToken(token);
    }
}
