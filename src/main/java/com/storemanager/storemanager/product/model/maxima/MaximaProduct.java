package com.storemanager.storemanager.product.model.maxima;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
@Data
public class MaximaProduct {

    private Attributes attributes;
    private List<Object> picking_actions;
    private List<Unit> units;
    private boolean is_adult;
    private boolean inFavorites;
    private boolean show_promo_label;
    private boolean show_promo_price;
    private boolean show_maxima_label;
    private Object giftsCampaignItems;
    private Object segment_id;
    private String id;
    private String title;
    private String category_id;
    private String category_name_full_path;
    private String category_path_url;
    private String root_category_id;
    private String brand_name;
    private int brand_id;
    private String shopcode;
    private double price;
    private String image;
    private String big_image;
    private String comparative_unit;
    private double comparative_unit_price;
    private double comparative_unit_price_brutto;
    private String status;
    private boolean own_inventory;
    @JsonProperty("ShowInOffersTo")
    private Date showInOffersTo;
    @JsonProperty("Url")
    private String url;
    @JsonProperty("ExternalSuppliers")
    private List<ExternalSupplier> externalSuppliers;
    private boolean is_made_in_Eu;
    private boolean is_made_in_Home_Country;
    private boolean is_available_for_donations;
    private String popUpText;
    private Extra extra;
    private double retail_price;
}
