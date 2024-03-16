package com.storemanager.storemanager.product.model.maxima;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
public class Attributes {

    private List<Object> list;
    private Additional additional;
}
