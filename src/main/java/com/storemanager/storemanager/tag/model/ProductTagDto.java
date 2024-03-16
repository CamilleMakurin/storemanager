package com.storemanager.storemanager.tag.model;

import com.storemanager.storemanager.product.model.Product;
import lombok.Data;

import java.util.List;
import java.util.UUID;

@Data
public class ProductTagDto {

    private String id;
    private String tags;
    private List<Product> products;

    public ProductTagDto() {
    }
}
