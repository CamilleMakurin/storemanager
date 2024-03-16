package com.storemanager.storemanager.tag;

import com.storemanager.storemanager.tag.model.ProductTag;
import com.storemanager.storemanager.tag.model.ProductTagDto;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.stream.Collectors;


@RestController
public class ProductTagController {

    private final ProductTagRepository repository;
    private final ProductTagService service;

    public ProductTagController(ProductTagRepository repository, ProductTagService service) {
        this.repository = repository;
        this.service = service;
    }


    @GetMapping(value = "/product-tag", produces = MediaType.TEXT_PLAIN_VALUE)
    public ResponseEntity<String> getProductTags() {
        try {
            HttpHeaders responseHeaders = new HttpHeaders();
            responseHeaders.set("Access-Control-Allow-Origin", "*");
            String responseBody = repository.getTags().entrySet()
                    .stream()
                    .map(Map.Entry::getValue)
                    .map(ProductTag::getTags)
                    .map(list -> list.get(0))
                    .collect(Collectors.joining(","));

           /* byte bytes[] = responseBody.getBytes("ISO-8859-1");
            responseBody = new String(bytes, "UTF-8");*/

            return ResponseEntity
                    .ok()
                    .headers(responseHeaders)
                    .body(responseBody);

        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(e.getMessage());
        }
    }

    @PostMapping(value = "/product-tag", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<String> createProductTag(@RequestBody ProductTagDto dto) {
        try {
            HttpHeaders responseHeaders = new HttpHeaders();
            responseHeaders.set("Access-Control-Allow-Origin", "*");
            service.createProductTag(dto);
            return ResponseEntity
                    .ok()
                    .headers(responseHeaders)
                    .body("TAG CREATED");

        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Failed to create tag: " + e.getMessage());
        }
    }

    @PutMapping(value = "/product-tag", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<String> updateProductTag(ProductTagDto dto) {
        try {
            HttpHeaders responseHeaders = new HttpHeaders();
            responseHeaders.set("Access-Control-Allow-Origin", "*");
            service.updateTag(dto);
            return ResponseEntity
                    .ok()
                    .headers(responseHeaders)
                    .body("TAG UPDATED");

        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Failed to update tag: " + e.getMessage());
        }
    }

    @DeleteMapping(value = "/product-tag", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<String> deleteProductTag(String id) {
        try {
            HttpHeaders responseHeaders = new HttpHeaders();
            responseHeaders.set("Access-Control-Allow-Origin", "*");
            service.removeTag(id);
            return ResponseEntity
                    .ok()
                    .headers(responseHeaders)
                    .body("TAG DELETED");

        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Failed to delete tag: " + e.getMessage());
        }
    }
}
