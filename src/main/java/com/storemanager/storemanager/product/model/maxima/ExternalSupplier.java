package com.storemanager.storemanager.product.model.maxima;

import lombok.Getter;
import lombok.Setter;

import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;


@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
public class ExternalSupplier {

    private int id;
    private int brand_id;
    private String shop_code;
    private List<Object> external_suppliers_details;
}
