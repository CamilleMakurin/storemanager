package com.storemanager.storemanager.tag.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.storemanager.storemanager.exception.StoreManagerException;
import com.storemanager.storemanager.product.model.Product;
import com.storemanager.storemanager.util.StoreManagerUtil;
import jakarta.persistence.*;
import lombok.Data;

import java.util.Comparator;
import java.util.List;
import java.util.UUID;

@Data
@Entity
public class ProductTag {

    public ProductTag() {
    }

    public ProductTag(List<String> tags, List<Product> products) {
        this.tags = tags;
        this.products = products;
    }

    @Id
    private String id;
    @ElementCollection
    private List<String> tags;
    @ManyToMany(targetEntity = Product.class)
    private List<Product> products;


    @JsonIgnore
    public Product getProductToBuy() {
        return products.stream()
                .min(Comparator.comparing(product -> StoreManagerUtil.convertPrice(product.getPricePerKg())))
                .orElseThrow(() -> new StoreManagerException("Failed to get the min priced product"));
    }
}
