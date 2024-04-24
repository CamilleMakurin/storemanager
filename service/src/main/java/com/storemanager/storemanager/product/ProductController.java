package com.storemanager.storemanager.product;

import java.util.Collections;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.storemanager.storemanager.product.model.Product;
import com.storemanager.storemanager.product.model.ProductList;

@RestController
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    //http://localhost:8080/product/search?search=testtest
    @GetMapping(value = "/product/search", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ProductResponse> getProducts(@RequestParam("search") String search,
            @RequestParam("source") String source,
            @RequestParam("source-limit") int maxProductsPerSource //max products pre Source
    ) {
        try {
            HttpHeaders responseHeaders = new HttpHeaders();
            responseHeaders.set("Access-Control-Allow-Origin", "*");
            ProductList result = service.search(search, source, maxProductsPerSource);

            return ResponseEntity
                    .ok()
                    .headers(responseHeaders)
                    .body(new ProductResponse(result));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(new ProductResponse(e.getMessage()));
        }
    }

    @PostMapping(value = "/product", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ProductResponse> createProduct(@RequestBody Product product
    ) {
        try {
            HttpHeaders responseHeaders = new HttpHeaders();
            responseHeaders.set("Access-Control-Allow-Origin", "*");
            service.createProduct(product);

            return ResponseEntity
                    .ok()
                    .headers(responseHeaders)
                    .body(new ProductResponse(new ProductList()));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(new ProductResponse(e.getMessage()));
        }
    }

    @GetMapping(value = "/product/{productId}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ProductResponse> getProduct(@PathVariable String productId) {
        try {
            HttpHeaders responseHeaders = new HttpHeaders();
            responseHeaders.set("Access-Control-Allow-Origin", "*");

            return ResponseEntity
                    .ok()
                    .headers(responseHeaders)
                    .body(new ProductResponse(new ProductList(Collections.singletonList(service.getProduct(productId)))));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(new ProductResponse(e.getMessage()));
        }
    }

}
