package com.storemanager.test.steps;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.storemanager.storemanager.user.User;
import com.storemanager.test.SpringCucumberTest;
import com.storemanager.test.client.StoreManagerApiAccessor;
import com.storemanager.test.dao.UserDao;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Given;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

public class UserSteps extends SpringCucumberTest {

    private String scenarioName;

    private final StoreManagerApiAccessor apiAccessor;
    private final UserDao userDao;

    public UserSteps(StoreManagerApiAccessor apiAccessor, UserDao userDao) {
        this.apiAccessor = apiAccessor;
        this.userDao = userDao;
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


}
