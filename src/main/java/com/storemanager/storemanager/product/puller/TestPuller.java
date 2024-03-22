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
        /*RimiProductPuller puller = new RimiProductPuller();
        ProductList productList = puller.pullProducts("maize");
        System.out.println("asdfsdfsdf");*/


        List<String >list = new ArrayList<>();
        list.add("11111");
        list.add("22222");
        list.add("33333");
        for (int i = 0; i < list.size(); i++) {
            list.remove(i);
        }
    }
}
