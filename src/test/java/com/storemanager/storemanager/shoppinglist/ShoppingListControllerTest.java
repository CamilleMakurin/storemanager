package com.storemanager.storemanager.shoppinglist;

import static org.apache.commons.lang3.RandomStringUtils.randomAlphanumeric;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Objects;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;

import com.storemanager.storemanager.shoppinglist.model.ShoppingList;
import com.storemanager.storemanager.shoppinglist.model.ShoppingListResponse;

@ExtendWith(MockitoExtension.class)
class ShoppingListControllerTest {

    @Mock
    private ShoppingListService shoppingListService;

    @InjectMocks
    private ShoppingListController shoppingListController;

    @Test
    void prepareShoppingListFromTags_success() {
        String productTags = "сметана, молоко, hleb, kolbasa";
        ShoppingListResponse expectedResponse = new ShoppingListResponse(new ShoppingList());
        when(shoppingListService.prepareShoppingList(productTags)).thenReturn(expectedResponse.getShoppingList());

        ResponseEntity<ShoppingListResponse> response = shoppingListController.prepareShoppingListFromTags(productTags);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatusCode.valueOf(200));
        assertThat(response.getBody()).isEqualTo(expectedResponse);
        HttpHeaders headers = response.getHeaders();
        assertThat(headers.get("Access-Control-Allow-Origin")).contains("*");
    }

    @Test
    void prepareShoppingListFromTags_emptyProductTags() {
        String productTags = "";
        ShoppingListResponse expectedResponse = new ShoppingListResponse(new ShoppingList());
        when(shoppingListService.prepareShoppingList(productTags)).thenReturn(expectedResponse.getShoppingList());

        ResponseEntity<ShoppingListResponse> response = shoppingListController.prepareShoppingListFromTags(productTags);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatusCode.valueOf(200));
        assertThat(response.getBody()).isEqualTo(expectedResponse);
        HttpHeaders headers = response.getHeaders();
        assertThat(headers.get("Access-Control-Allow-Origin")).contains("*");
    }

    @Test
    void prepareShoppingListFromTags_nullProductTags() {
        ShoppingListResponse expectedResponse = new ShoppingListResponse(new ShoppingList());
        when(shoppingListService.prepareShoppingList(null)).thenReturn(expectedResponse.getShoppingList());

        ResponseEntity<ShoppingListResponse> response = shoppingListController.prepareShoppingListFromTags(null);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatusCode.valueOf(200));
        assertThat(response.getBody()).isEqualTo(expectedResponse);
        HttpHeaders headers = response.getHeaders();
        assertThat(headers.get("Access-Control-Allow-Origin")).contains("*");
    }

    @Test
    void getShoppingList_success() {
        ShoppingListResponse expectedResponse = new ShoppingListResponse(new ShoppingList());
        when(shoppingListService.getActiveShoppingList()).thenReturn(expectedResponse.getShoppingList());

        ResponseEntity<ShoppingListResponse> response = shoppingListController.getShoppingList();

        assertThat(response.getStatusCode()).isEqualTo(HttpStatusCode.valueOf(200));
        assertThat(response.getBody()).isEqualTo(expectedResponse);
        HttpHeaders headers = response.getHeaders();
        assertThat(headers.get("Access-Control-Allow-Origin")).contains("*");
    }

    @Test
    void archiveShoppingList_success() {
        String shoppingListId = randomAlphanumeric(5, 10);

        ResponseEntity<ShoppingListResponse> response = shoppingListController.archiveShoppingList(shoppingListId);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatusCode.valueOf(200));
        verify(shoppingListService, times(1)).archiveShoppingList(shoppingListId);
    }

    @Test
    void archiveShoppingList_invalidId() {
        String shoppingListId = randomAlphanumeric(5, 10);
        doThrow(new RuntimeException("Invalid ID")).when(shoppingListService).archiveShoppingList(shoppingListId);

        ResponseEntity<ShoppingListResponse> response = shoppingListController.archiveShoppingList(shoppingListId);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatusCode.valueOf(500));
        assertThat(Objects.requireNonNull(response.getBody()).getError()).contains("Invalid ID");
    }

}

