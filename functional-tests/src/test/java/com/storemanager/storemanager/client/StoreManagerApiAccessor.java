package com.storemanager.storemanager.client;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.storemanager.storemanager.Endpoints;
import com.storemanager.storemanager.shoppinglist.model.ShoppingListResponse;
import com.storemanager.storemanager.user.User;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

public class StoreManagerApiAccessor {

    private static StoreManagerApiAccessor instance;
    private ObjectMapper mapper;

    public static StoreManagerApiAccessor getInstance() {
        if (instance == null) {
            instance = new StoreManagerApiAccessor();
        }
        return instance;
    }

    public StoreManagerApiAccessor() {
        this.mapper = new ObjectMapper();
    }

    public String login(String userName, String password) throws JsonProcessingException {
        User user = new User(userName, password);
        ResponseEntity<String> response = HttpClient.getInstance().doPost(Endpoints.LOGIN, mapper.writeValueAsString(user), String.class);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        String token = response.getBody();
        assertNotNull(token);
        return token;
    }

    public ShoppingListResponse createShoppingList(String userToken, String tags) {
        ResponseEntity<ShoppingListResponse> response = HttpClient.getInstance().doPost(Endpoints.SHOPPING_LIST, userToken, tags, ShoppingListResponse.class);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        return response.getBody();
    }
}
