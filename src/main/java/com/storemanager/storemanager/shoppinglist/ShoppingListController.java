package com.storemanager.storemanager.shoppinglist;

import com.storemanager.storemanager.shoppinglist.model.ShoppingListResponse;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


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
    public ResponseEntity<ShoppingListResponse> prepareShoppingListFromTags(@RequestBody String productTags) {
        try {
            HttpHeaders responseHeaders = new HttpHeaders();
            responseHeaders.set("Access-Control-Allow-Origin", "*");
            return ResponseEntity
                    .ok()
                    .headers(responseHeaders)
                    .body(new ShoppingListResponse(shoppingListService.prepareShoppingList(productTags)));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(new ShoppingListResponse(e.getMessage()));
        }
    }

    @GetMapping(value = "/shopping-list", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ShoppingListResponse> getShoppingList() {
        try {
            HttpHeaders responseHeaders = new HttpHeaders();
            responseHeaders.set("Access-Control-Allow-Origin", "*");
            return ResponseEntity
                    .ok()
                    .headers(responseHeaders)
                    .body(new ShoppingListResponse(shoppingListService.getActiveShoppingList()));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(new ShoppingListResponse(e.getMessage()));
        }
    }

    @PostMapping(value = "/shopping-list/{shoppingListId}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ShoppingListResponse> archiveShoppingList(@PathVariable String shoppingListId) {
        try {
            HttpHeaders responseHeaders = new HttpHeaders();
            responseHeaders.set("Access-Control-Allow-Origin", "*");
            shoppingListService.archiveShoppingList(shoppingListId);
            return ResponseEntity
                    .ok()
                    .headers(responseHeaders).build();
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(new ShoppingListResponse(e.getMessage()));
        }
    }
}
