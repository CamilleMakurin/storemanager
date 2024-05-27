package com.storemanager.test.client;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.storemanager.storemanager.product.ProductResponse;
import com.storemanager.storemanager.shoppinglist.model.ShoppingListResponse;
import com.storemanager.storemanager.tag.model.ProductTagDto;
import com.storemanager.storemanager.user.UserResponse;
import com.storemanager.storemanager.user.model.User;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.HashMap;
import java.util.List;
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

    public ResponseEntity<String> login(User user) throws JsonProcessingException {
        return httpClient.doPostWithBodyWithToken(Endpoints.LOGIN, mapper.writeValueAsString(user), String.class);
    }

    public ShoppingListResponse createShoppingList(String userToken, String tags) {
        ResponseEntity<ShoppingListResponse> response = httpClient.doPostWithBodyWithToken(Endpoints.SHOPPING_LIST, userToken, tags, ShoppingListResponse.class);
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

    public ResponseEntity<ProductResponse> searchProducts(String userToken, String searchString, String source, String sourceLimit) {
        return httpClient.doGetWithParams(Endpoints.PRODUCT_SEARCH + "?search={search}&source={source}&source-limit={source-limit}",
                userToken,
                Map.of("search", searchString, "source", source, "source-limit", sourceLimit),
                ProductResponse.class);
    }

    public ResponseEntity<String> getProductTags(String testToken) {
        ResponseEntity<String> response = httpClient.doGet(Endpoints.PRODUCT_TAG, testToken, String.class);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        return response;
    }

    public ResponseEntity<String> createProductTag(String testToken, ProductTagDto dto) throws JsonProcessingException {
        ResponseEntity<String> response = httpClient.doPostWithBody(Endpoints.PRODUCT_TAG, testToken, mapper.writeValueAsString(dto), String.class);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        return response;
    }

    public ResponseEntity<String> createUser(String userName, String password) throws JsonProcessingException {
        User user = new User(userName, password);
        return httpClient.doPostWithBodyWithToken(Endpoints.USER_REGISTRATION, mapper.writeValueAsString(user), String.class);
    }

    public ResponseEntity<UserResponse> getUsers(String token) {
        ResponseEntity<UserResponse> response = httpClient.doGet(Endpoints.USER, token, UserResponse.class);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        return response;
    }

    public ResponseEntity<UserResponse> getUsersWithQuery(String token, String query) {
        Map<String, String> params = new HashMap<>();
        params.put("q", query);
        ResponseEntity<UserResponse> response = httpClient.doGetWithParams(Endpoints.USER, token, params, UserResponse.class);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        return response;
    }

    public ResponseEntity<String> createUserGroup(User user, String token) throws JsonProcessingException {
        ResponseEntity<String> response = httpClient.doPostWithBody(Endpoints.USER_GROUP, token, mapper.writeValueAsString(user), String.class);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        return response;
    }
}
