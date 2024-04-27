package com.storemanager.storemanager.product.model.promo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
public class LogisticScheme {
    private String transportGroup;
    private String transportGroupString;
    private String region;
    private String warehouse;
}
