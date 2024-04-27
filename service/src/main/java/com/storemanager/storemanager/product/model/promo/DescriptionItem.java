package com.storemanager.storemanager.product.model.promo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
public class DescriptionItem {
    private String id;
    private String title;
    private String description;
}
