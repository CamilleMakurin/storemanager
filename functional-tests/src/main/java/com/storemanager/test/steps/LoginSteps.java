package com.storemanager.test.steps;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.storemanager.test.SpringCucumberTest;
import com.storemanager.test.client.StoreManagerApiAccessor;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Given;

public class LoginSteps extends SpringCucumberTest {

    private String currentScenarioName;

    private final StoreManagerApiAccessor apiAccessor;

    public LoginSteps(StoreManagerApiAccessor apiAccessor) {
        this.apiAccessor = apiAccessor;
    }

    @Before
    public void before(Scenario scenario) {
        String scenarioName = scenario.getName();
        TestContext.init(scenarioName);
        currentScenarioName = scenarioName;
    }

    @Given("user is logged in with username {string} and with password {string}")
    public void login(String userName, String password) throws JsonProcessingException {
        String token = apiAccessor.login(userName, password);
        TestContext context = TestContext.init(currentScenarioName);
        context.setTestToken(token);
    }
}
