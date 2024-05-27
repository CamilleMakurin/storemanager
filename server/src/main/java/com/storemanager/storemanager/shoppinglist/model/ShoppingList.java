package com.storemanager.storemanager.shoppinglist.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.storemanager.storemanager.product.model.Product;
import com.storemanager.storemanager.user.model.User;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@Entity
@NoArgsConstructor
@Table(name = "shopping_list")
public class ShoppingList {

    @Id
    private String id;
    @ManyToMany(targetEntity = Product.class)
    private List<Product> products = new ArrayList<>();
    @ManyToOne(targetEntity = User.class)
    private User user;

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
