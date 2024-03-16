package com.storemanager.storemanager.shopinglist.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.storemanager.storemanager.product.model.Source;
import com.storemanager.storemanager.product.model.Product;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Data
public class ShoppingList {

    public ShoppingList(){
    }

    private List<Product> products = new ArrayList<>();

    @JsonIgnore
    public void addProduct(Product product) {
        products.add(product);
    }

    @JsonIgnore
    public String print() {
        StringBuilder sb = new StringBuilder();
        appendFor(Source.MAXIMA, sb);
        appendFor(Source.RIMI, sb);
        appendFor(Source.PROMO, sb);
        return sb.toString();

    }

    private void appendFor(Source source, StringBuilder sb) {
        List<Product> sourceProducts = products.stream()
                .filter(p -> source == p.getSource()).collect(Collectors.toList());
        if (!sourceProducts.isEmpty()) {
            sb.append(source.name());
            sb.append(":\n");
            sourceProducts.forEach(p -> sb.append(p.getName())
                    .append(" ")
                    .append(p.getPrice())
                    .append("\n"));
            sb.append("\n");
        }
    }

    @JsonIgnore
    public boolean isEmpty(){
        return products.isEmpty();
    }
}
