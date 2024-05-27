package com.storemanager.test.steps;


import com.storemanager.storemanager.user.model.User;
import lombok.Data;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Data
public class TestContext {

    private static Map<String, TestContext> contexts = new HashMap<>();

    public static TestContext init(String name) {
        TestContext context = contexts.get(name);
        if (context == null) {
            context = new TestContext();
            contexts.put(name, context);
        }
        return context;
    }

    public static TestContext getContext(String name) {
        return contexts.get(name);
    }

    private String testToken;
    private Map<String, List<Object>> responses = new HashMap<>();
    private User loggedInUser;


    public Object getLastResponse(String key) {
        List<Object> objects = responses.get(key);
        return objects.get(objects.size() - 1);
    }

    public Object getPreviousResponse(String key) {
        List<Object> objects = responses.get(key);
        return objects.get(objects.size() - 2);
    }

    public void addResponse(String responseKey, Object shoppingListResponse) {
        List<Object> list = responses.get(responseKey);
        if (list == null) {
            list = new ArrayList<>();
        }
        list.add(shoppingListResponse);
        responses.put(responseKey, list);
    }

    public void setLoggedInUser(User user) {
        loggedInUser = user;
    }
}
