package com.storemanager.storemanager.cache;

import com.storemanager.storemanager.product.ProductResponse;
import com.storemanager.storemanager.product.ProductService;
import com.storemanager.storemanager.product.model.Product;
import com.storemanager.storemanager.product.model.ProductList;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;


@RestController
public class CacheController {

    private final Cache cache;

    public CacheController(Cache cache) {
        this.cache = cache;
    }

    @GetMapping(value = "/cache", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ProductResponse> clearCache() {
        try {
            HttpHeaders responseHeaders = new HttpHeaders();
            cache.clearCache();
            return ResponseEntity
                    .ok()
                    .headers(responseHeaders)
                    .build();

        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(new ProductResponse(e.getMessage()));
        }
    }


}
