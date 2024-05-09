package com.storemanager.test.client;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.storemanager.storemanager.shoppinglist.model.ShoppingListResponse;
import com.storemanager.storemanager.user.User;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Map;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

public class StoreManagerApiAccessor {

    private final HttpClient httpClient;

    private ObjectMapper mapper;

    public StoreManagerApiAccessor(HttpClient httpClient) {
        this.httpClient = httpClient;
        this.mapper = new ObjectMapper();
    }

    public String login(String userName, String password) throws JsonProcessingException {
        User user = new User(userName, password);
        ResponseEntity<String> response = httpClient.doPostWithBodyWithoutToken(Endpoints.LOGIN, mapper.writeValueAsString(user), String.class);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        String body = response.getBody();
        assertNotNull(body);
        String token = extractToken(body);
        return token;
    }

    private String extractToken(String body) throws JsonProcessingException {
        TypeReference<Map<String, String>> typeRef = new TypeReference<>() {
        };

        Map<String, String> map = mapper.readValue(body, typeRef);
        String token = map.get("token");
        assertNotNull(token);
        return token;
    }

    public ShoppingListResponse createShoppingList(String userToken, String tags) {
        ResponseEntity<ShoppingListResponse> response = httpClient.doPostWithBodyWithoutToken(Endpoints.SHOPPING_LIST, userToken, tags, ShoppingListResponse.class);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        return response.getBody();
    }

    public ShoppingListResponse getShoppingList(String userToken) {
        ResponseEntity<ShoppingListResponse> response = httpClient.doGet(Endpoints.SHOPPING_LIST, userToken, ShoppingListResponse.class);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        return response.getBody();
    }

    public ShoppingListResponse archiveShoppingList(String id, String userToken) {
        ResponseEntity<ShoppingListResponse> response = httpClient.doPost(Endpoints.SHOPPING_LIST + "/" + id, userToken, ShoppingListResponse.class);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        return response.getBody();
    }
}
