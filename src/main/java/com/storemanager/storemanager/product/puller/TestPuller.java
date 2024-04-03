package com.storemanager.storemanager.product.puller;

import com.storemanager.storemanager.product.model.ProductList;
import jdk.swing.interop.SwingInterOpUtils;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.firefox.FirefoxBinary;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class TestPuller {

    public static void main(String[] args) throws IOException {
        //RimiProductPuller puller = new RimiProductPuller();
        //MaximaProductPuller puller = new MaximaProductPuller();
        PromoProductPuller puller = new PromoProductPuller();
        ProductList productList = puller.pullProducts("baltmaize zeltene");
        System.out.println("asdfsdfsdf");

    }
}
