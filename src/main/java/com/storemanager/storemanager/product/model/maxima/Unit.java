package com.storemanager.storemanager.product.model.maxima;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
public class Unit {

    private int id;
    private double price;
    private String unit;
    private double min;
    private double max;
    private double step;
    private double defaultValue;
    private double retail_price;
}
