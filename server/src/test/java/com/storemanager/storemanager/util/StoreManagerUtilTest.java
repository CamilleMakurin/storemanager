package com.storemanager.storemanager.util;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class StoreManagerUtilTest {

    @Test
    void convertPrice_withComma() {
        String price = "12,23 eur/kg";

        Double result = StoreManagerUtil.convertPrice(price);

        assertThat(result).isEqualTo(12.23);
    }

    @Test
    void convertPrice_withDot() {
        String price = "12.23 eur/kg";

        Double result = StoreManagerUtil.convertPrice(price);

        assertThat(result).isEqualTo(12.23);
    }

    @Test
    void convertPrice_withoutDecimal() {
        String price = "12 eur/kg";

        Double result = StoreManagerUtil.convertPrice(price);

        assertThat(result).isEqualTo(12.0);
    }

    @Test
    void convertPrice_withoutUnit() {
        String price = "12.23";

        Double result = StoreManagerUtil.convertPrice(price);

        assertThat(result).isEqualTo(12.23);
    }

    @Test
    void convertPrice_withoutDecimalAndUnit() {
        String price = "12";

        Double result = StoreManagerUtil.convertPrice(price);

        assertThat(result).isEqualTo(12.0);
    }

    @Test
    void convertPrice_invalidFormat() {
        String price = "invalid price";

        Double result = StoreManagerUtil.convertPrice(price);

        assertThat(result).isEqualTo(-1d);
    }

    @Test
    void convertPrice_emptyString() {
        String price = "";

        Double result = StoreManagerUtil.convertPrice(price);

        assertThat(result).isEqualTo(-1d);
    }

    @Test
    void convertPrice_nullInput() {
        String price = null;

        Double result = StoreManagerUtil.convertPrice(price);

        assertThat(result).isEqualTo(-1d);
    }


    @Test
    void trimSearchResultScript() {
        String script = "\n" +
                "            window.b_productList = [{\"attributes\":{\"list\":[],\"additional\":{\"sugar_free\":false,\"e_free\":false,\"lactose_free\":false,\"gluten_free\":false,\"eco\":false,\"frozen\":false,\"is_for_vegetarians\":true,\"mince\":false,\"thin_slice\":false,\"disembowel\":false}},\"picking_actions\":[],\"units\":[{\"id\":0,\"price\":10.9900,\"retail_price\":14.9900,\"unit\":\"kg\",\"min\":0.5,\"max\":10.0,\"step\":0.5,\"defaultValue\":0.5}],\"is_adult\":false,\"inFavorites\":false,\"extra\":{\"is_sellout\":true,\"discount\":0.0,\"buy_x_quantity_for_y_price_promo\":null,\"buy_x_or_more_promo\":null,\"maxi_pack_price_promo\":null,\"is_with_card\":true,\"extra_loyalty_points\":null,\"is_new\":false,\"is_top\":false,\"is_time\":null,\"is_today\":false,\"is_gift_available\":false,\"is_not_available_for_cnc\":false,\"is_not_available_for_pup\":false},\"show_promo_label\":true,\"show_promo_price\":true,\"show_maxima_label\":false,\"inventory_type\":1,\"show_promo_surrogate\":false,\"giftsCampafor_donations\":true}]; \n" +
                "    ";

        String result = StoreManagerUtil.trimSearchResultScript(script);

        assertThat(result).isEqualTo("[{\"attributes\":{\"list\":[],\"additional\":{\"sugar_free\":false,\"e_free\":false,\"lactose_free\":false,\"gluten_free\":false,\"eco\":false,\"frozen\":false,\"is_for_vegetarians\":true,\"mince\":false,\"thin_slice\":false,\"disembowel\":false}},\"picking_actions\":[],\"units\":[{\"id\":0,\"price\":10.9900,\"retail_price\":14.9900,\"unit\":\"kg\",\"min\":0.5,\"max\":10.0,\"step\":0.5,\"defaultValue\":0.5}],\"is_adult\":false,\"inFavorites\":false,\"extra\":{\"is_sellout\":true,\"discount\":0.0,\"buy_x_quantity_for_y_price_promo\":null,\"buy_x_or_more_promo\":null,\"maxi_pack_price_promo\":null,\"is_with_card\":true,\"extra_loyalty_points\":null,\"is_new\":false,\"is_top\":false,\"is_time\":null,\"is_today\":false,\"is_gift_available\":false,\"is_not_available_for_cnc\":false,\"is_not_available_for_pup\":false},\"show_promo_label\":true,\"show_promo_price\":true,\"show_maxima_label\":false,\"inventory_type\":1,\"show_promo_surrogate\":false,\"giftsCampafor_donations\":true}]");
    }

}
