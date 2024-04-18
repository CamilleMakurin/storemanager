package com.storemanager.storemanager.product.model.promo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Tare {
    private double tarePrice;
    private int tareAmount;
}
