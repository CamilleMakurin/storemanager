package com.storemanager.storemanager.product.model.promo;

import lombok.Data;

import java.util.List;
@Data
public class Filter {
    private String id;
    private String name;
    private List<Value> values;
}
