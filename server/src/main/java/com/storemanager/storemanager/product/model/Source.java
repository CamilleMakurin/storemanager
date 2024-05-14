package com.storemanager.storemanager.product.model;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public enum Source {

    RIMI,
    PROMO,
    MAXIMA,
    MOCK1,
    MOCK2,
    ABRANDS,
    MEGO;


    public static List<Source> parseSources(String source) {
        if (source == null || "ALL".equalsIgnoreCase(source)) {
            return List.of(RIMI, PROMO, MAXIMA, MEGO, ABRANDS);
        }
        return Arrays
                .stream(source.split(","))
                .map(Source::valueOf)
                .collect(Collectors.toList());
    }
}
