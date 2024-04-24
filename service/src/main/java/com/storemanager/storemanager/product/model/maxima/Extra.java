package com.storemanager.storemanager.product.model.maxima;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
public class Extra {

        private boolean is_sellout;
        private double discount;
        private Object buy_x_quantity_for_y_price_promo;
        private Object buy_x_or_more_promo;
        private Object maxi_pack_price_promo;
        private boolean is_with_card;
        private Object extra_loyalty_points;
        private boolean is_new;
        private boolean is_top;
        private Object is_time;
        private boolean is_today;
        private boolean is_gift_available;
        private boolean is_not_available_for_cnc;
        private boolean is_not_available_for_pup;
}
