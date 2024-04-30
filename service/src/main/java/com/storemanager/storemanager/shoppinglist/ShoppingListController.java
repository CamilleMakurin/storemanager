package com.storemanager.storemanager.shoppinglist;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.storemanager.storemanager.shoppinglist.model.ShoppingListResponse;

@RestController
public class ShoppingListController {
    private final ShoppingListService shoppingListService;

    public ShoppingListController(ShoppingListService shoppingListService) {
        this.shoppingListService = shoppingListService;
    }

    /**
     * {
     * сметана,
     * молоко,
     * hleb
     * kolbasa
     * }
     *
     * @param productTags
     * @return
     */
    @PostMapping(value = "/shopping-list", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ShoppingListResponse> prepareShoppingListFromTags(@RequestBody String productTags,
                                                                            @RequestHeader("token") String token) {
        try {
            return ResponseEntity
                    .ok()
                    .body(new ShoppingListResponse(shoppingListService.prepareShoppingList(productTags, token)));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(new ShoppingListResponse(e.getMessage()));
        }
    }

    @GetMapping(value = "/shopping-list", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ShoppingListResponse> getShoppingList(@RequestHeader("token") String token) {
        try {
            return ResponseEntity
                    .ok()
                    .body(new ShoppingListResponse(shoppingListService.getActiveShoppingList(token)));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(new ShoppingListResponse(e.getMessage()));
        }
    }

    @PostMapping(value = "/shopping-list/{shoppingListId}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ShoppingListResponse> archiveShoppingList(@PathVariable String shoppingListId) {
        try {
            shoppingListService.archiveShoppingList(shoppingListId);
            return ResponseEntity
                    .ok()
                    .build();
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(new ShoppingListResponse(e.getMessage()));
        }
    }
}
