package com.storemanager.test.steps;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.storemanager.storemanager.user.model.User;
import com.storemanager.storemanager.user.model.UserGroup;
import com.storemanager.storemanager.user.model.UserRole;
import com.storemanager.test.SpringCucumberTest;
import com.storemanager.test.client.StoreManagerApiAccessor;
import com.storemanager.test.dao.UserDao;
import com.storemanager.test.dao.UserGroupDao;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Given;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Map;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class UserGroupSteps extends SpringCucumberTest {

    private String scenarioName;

    private final StoreManagerApiAccessor apiAccessor;
    private final UserGroupDao userGroupDao;
    private final UserDao userDao;

    public UserGroupSteps(StoreManagerApiAccessor apiAccessor, UserGroupDao userGroupDao, UserDao userDao) {
        this.apiAccessor = apiAccessor;
        this.userGroupDao = userGroupDao;
        this.userDao = userDao;
    }

    @Before
    public void before(Scenario scenario) {
        String scenarioName = scenario.getName();
        TestContext.init(scenarioName);
        this.scenarioName = scenarioName;
    }

    @Given("user adds user to new group")
    public void createNewGroup(DataTable table) throws JsonProcessingException {
        Map<String, String> userData = table.asMaps(String.class, String.class).get(0);
        User user = new User();
        user.setId(userData.get("id"));
        user.setName(userData.get("name"));
        user.setPassword(userData.get("password"));
        user.setRole(UserRole.valueOf(userData.get("role")));

        ResponseEntity<String> response = apiAccessor.createUserGroup(user, TestContext.getContext(scenarioName).getTestToken());
        TestContext.getContext(scenarioName).addResponse("createUserGroup", response);
        TestContext.getContext(scenarioName).addResponse("addedUser", user);
    }

    @Given("new group is created")
    public void verifyUserGroup() throws JsonProcessingException {
        ResponseEntity<String> response = (ResponseEntity<String>) TestContext.getContext(scenarioName).getLastResponse("createUserGroup");
        UserGroup userGroup = userGroupDao.get(response.getBody());
        List<User> groupMembers = userGroup.getGroupMembers();
        assertEquals(2, groupMembers.size());
        User newUser = (User) TestContext.getContext(scenarioName).getLastResponse("addedUser");
        assertTrue(groupMembers.contains(newUser));
        User loggedInUser = userDao.get(TestContext.getContext(scenarioName).getLoggedInUser().getName());
        assertTrue(groupMembers.contains(loggedInUser));
        assertEquals(loggedInUser.getId(), userGroup.getGroupOwner().getId());
        assertEquals(loggedInUser.getName(), userGroup.getGroupOwner().getName());
    }


    @Given("clean up user group")
    public void cleanUpUserGroup() throws JsonProcessingException {
        ResponseEntity<String> response = (ResponseEntity<String>) TestContext.getContext(scenarioName).getLastResponse("createUserGroup");
        UserGroup userGroup = userGroupDao.get(response.getBody());
        userGroupDao.delete(userGroup);
    }
}
