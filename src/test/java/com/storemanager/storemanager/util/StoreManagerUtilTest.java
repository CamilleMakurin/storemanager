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
}
