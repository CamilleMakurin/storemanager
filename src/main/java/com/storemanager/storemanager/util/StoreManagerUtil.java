package com.storemanager.storemanager.util;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class StoreManagerUtil {
    private static Pattern price_pattern = Pattern.compile("[0-9]+[,|.][0-9]+");

    /**
     * Converts price string in format 1.23 eur/kg, 1,23 eur/kg 1,23 eur etc to integer
     *
     * @param price
     * @return integer value of price
     */
    public static Integer convertPrice(String price) {
        try {
            Matcher matcher = price_pattern.matcher(price);
            Integer thePricePerKg = -1;
            if (matcher.find()) {
                thePricePerKg = Integer.parseInt(matcher.group(1));
            }
            return thePricePerKg;
        } catch (Exception e) {
            System.out.println("Failed to parse price: " + price);
            return -1;
        }
    }
}
