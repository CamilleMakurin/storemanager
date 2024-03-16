package com.storemanager.storemanager.product.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.UUID;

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



    public Product() {
        //this.id = UUID.randomUUID().toString();
    }

    public Product(String name, String price, String pricePerKg, Source source) {
        this.name = name;
        this.price = price;
        this.pricePerKg = pricePerKg;
        this.source = source;
    }
}
