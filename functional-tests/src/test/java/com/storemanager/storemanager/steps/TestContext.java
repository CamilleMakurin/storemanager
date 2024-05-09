package com.storemanager.storemanager.steps;


import lombok.Data;

import java.util.HashMap;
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
    private Map<String, Object> response;


  /*  public String getTestToken() {
        return testToken;
    }

    public void setTestToken(String testToken) {
        this.testToken = testToken;
    }

    public Map<String, Object> getResponse() {
        return response;
    }

    public void setResponse(Map<String, Object> response) {
        this.response = response;
    }*/
}
