package com.storemanager.storemanager.util;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class StoreManagerUtil {
    private static final Pattern price_pattern = Pattern.compile("[0-9]+([,|.][0-9]+)?");

    /**
     * Converts price string in format 1.23 eur/kg, 1,23 eur/kg 1,23 eur etc to integer
     *
     * @param price
     * @return integer value of price
     */
    public static Double convertPrice(String price) {
        try {
            price = price.replace(",", ".");
            Matcher matcher = price_pattern.matcher(price);
            Double thePricePerKg = -1d;
            if (matcher.find()) {
                thePricePerKg = Double.parseDouble(matcher.group(0));
            }
            return thePricePerKg;
        } catch (Exception e) {
            System.out.println("Failed to parse price: " + price);
            return -1d;
        }
    }

    public static String trimSearchResultScript(String searchResultScript) {
        searchResultScript = searchResultScript.replace(" window.b_productList = ", "").replace("\n","");
        searchResultScript = searchResultScript.trim();
        searchResultScript = searchResultScript.substring(0, (searchResultScript.length() - 1));
        return searchResultScript;
    }
}
