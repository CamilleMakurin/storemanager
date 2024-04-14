package com.storemanager.storemanager.product.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Objects;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
@Table(name = "PRODUCT")
public class Product {

    @Id
    @Column(name = "ID")
    private String id;

    @Column(name = "NAME")
    private String name;

    @Column(name = "PRICE")
    private String price;

    @Column(name = "PRICE_PER_KG")
    private String pricePerKg;

    @Column(name = "IMAGE_LINK")
    private String imageLink;

    @Column(name = "SOURCE")
    @Enumerated(EnumType.STRING)
    private Source source;

    public Product(String name, String price, String pricePerKg, Source source) {
        this.name = name;
        this.price = price;
        this.pricePerKg = pricePerKg;
        this.source = source;
    }

    @Override
    public String toString() {
        return "Product{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", price='" + price + '\'' +
                ", pricePerKg='" + pricePerKg + '\'' +
                ", imageLink='" + imageLink + '\'' +
                ", source=" + source +
                '}';
    }

    @JsonIgnore
    public boolean isValid() {
        boolean isValid = id != null && name != null && price != null && pricePerKg != null && imageLink != null && source != null;
        if (!isValid) {
            System.out.println("Product: " + name + " is invalid." + this);
        }
        return isValid;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Product product)) return false;
        return Objects.equals(getId(), product.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId());
    }

    @JsonIgnore
    public boolean matchesSearch(String search) {
        String[] tokens = search.split(" ");
        if (tokens.length > 1) {
            for (String token : tokens) {
                if (!this.name.toUpperCase().contains(token.toUpperCase())) {
                    return false;
                }
            }
        } else {
            return this.name.toUpperCase().contains(search.toUpperCase());
        }
        return true;
    }
}
