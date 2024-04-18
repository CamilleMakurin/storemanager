package com.storemanager.storemanager.util_test;

import static org.apache.commons.rng.simple.RandomSource.XO_RO_SHI_RO_128_PP;

import java.text.DecimalFormat;

import org.apache.commons.rng.UniformRandomProvider;

public class GenericUtils {
    private static final UniformRandomProvider rng = XO_RO_SHI_RO_128_PP.create();
    private static final DecimalFormat DECIMAL_FORMAT = new DecimalFormat("#.00");

    public static double getRandomPrice(double fromIncluding, double toExcluding) {
        double rawPrice = rng.nextDouble(fromIncluding, toExcluding);
        return Double.parseDouble(DECIMAL_FORMAT.format(rawPrice));
    }
}
