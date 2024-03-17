package com.storemanager.storemanager.shopinglist.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.storemanager.storemanager.product.model.Source;
import com.storemanager.storemanager.product.model.Product;
import jakarta.persistence.*;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Data
@Entity
public class ShoppingList {

    public ShoppingList(){
    }

    @Id
    private String id;
    @ManyToMany(targetEntity = Product.class)
    private List<Product> products = new ArrayList<>();

    @Enumerated(EnumType.STRING)
    private ShoppingListStatus status;

    @JsonIgnore
    public void addProduct(Product product) {
        products.add(product);
    }

    @JsonIgnore
    public boolean isEmpty(){
        return products.isEmpty();
    }
}
