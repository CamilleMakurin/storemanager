package com.storemanager.storemanager.product.model.promo;

import lombok.Data;

@Data
public class Category {
    private String id;
    private String name;
    private Object urlSlug;
    private Object urlSlugEn;
    private String parent;
    private int productCount;
    private String icon;
    private String webIcon;
    private String headerImage;
}
