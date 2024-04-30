package com.storemanager.storemanager.product;

import java.util.Collections;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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
            ProductList result = service.search(search, source, maxProductsPerSource);

            return ResponseEntity
                    .ok()
                    .body(new ProductResponse(result));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(new ProductResponse(e.getMessage()));
        }
    }

    @PostMapping(value = "/product", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ProductResponse> createProduct(@RequestBody Product product) {
        try {
            service.createProduct(product);
            return ResponseEntity
                    .ok()
                    .body(new ProductResponse(new ProductList()));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(new ProductResponse(e.getMessage()));
        }
    }

    @GetMapping(value = "/product/{productId}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ProductResponse> getProduct(@PathVariable String productId) {
        try {
            return ResponseEntity
                    .ok()
                    .body(new ProductResponse(new ProductList(Collections.singletonList(service.getProduct(productId)))));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(new ProductResponse(e.getMessage()));
        }
    }

}
