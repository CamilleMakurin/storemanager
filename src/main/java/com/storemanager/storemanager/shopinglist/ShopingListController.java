package com.storemanager.storemanager.shopinglist;

import com.storemanager.storemanager.shopinglist.model.ShopingListResponse;
import com.storemanager.storemanager.shopinglist.model.ShoppingList;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
public class ShopingListController {
    private final ShopingListService shopingListService;

    public ShopingListController(ShopingListService shopingListService) {
        this.shopingListService = shopingListService;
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
    public ResponseEntity<ShopingListResponse> prepareShoppingListFromTags(@RequestBody String productTags) {
        try {
            HttpHeaders responseHeaders = new HttpHeaders();
            responseHeaders.set("Access-Control-Allow-Origin", "*");
            return ResponseEntity
                    .ok()
                    .headers(responseHeaders)
                    .body(new ShopingListResponse(shopingListService.prepareShoppingList(productTags)));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(new ShopingListResponse(e.getMessage()));
        }
    }

    @GetMapping(value = "/shopping-list", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ShopingListResponse> getShoppingList() {
        try {
            HttpHeaders responseHeaders = new HttpHeaders();
            responseHeaders.set("Access-Control-Allow-Origin", "*");
            return ResponseEntity
                    .ok()
                    .headers(responseHeaders)
                    .body(new ShopingListResponse(shopingListService.getActiveShoppingList()));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(new ShopingListResponse(e.getMessage()));
        }
    }

    @PostMapping(value = "/shopping-list/{shoppingListId}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ShopingListResponse> archiveShoppingList(@PathVariable String shoppingListId) {
        try {
            HttpHeaders responseHeaders = new HttpHeaders();
            responseHeaders.set("Access-Control-Allow-Origin", "*");
            shopingListService.archiveShoppingList(shoppingListId);
            return ResponseEntity
                    .ok()
                    .headers(responseHeaders).build();
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(new ShopingListResponse(e.getMessage()));
        }
    }
}
