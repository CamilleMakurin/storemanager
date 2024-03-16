package com.storemanager.storemanager.tag.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.storemanager.storemanager.exception.StoreManagerException;
import com.storemanager.storemanager.product.model.Product;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.Data;

import java.util.Comparator;
import java.util.List;
import java.util.UUID;

@Data
public class ProductTag {

    public ProductTag(){

    }

    public ProductTag(List<String> tags, List<Product> products) {
        this.id = UUID.randomUUID().toString();
        this.tags = tags;
        this.products = products;
    }

    private String id;
    private List<String> tags;
    private List<Product> products;


    @JsonIgnore
    public Product getProductToBuy() {
        return products.stream()
                .min(Comparator.comparing(Product::getPricePerKg))
                .orElseThrow(() -> new StoreManagerException("Failed to get the min priced product"));
    }
}
