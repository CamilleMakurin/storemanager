package com.storemanager.storemanager.tag.model;

import java.util.List;

import com.storemanager.storemanager.product.model.Product;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
public class ProductTagDto {

    private String id;
    private String tags;
    private List<Product> products;
}
