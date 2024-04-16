package com.storemanager.storemanager.shoppinglist.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.storemanager.storemanager.product.model.Product;
import jakarta.persistence.*;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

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
