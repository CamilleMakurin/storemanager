package com.storemanager.storemanager.product.puller;

import com.storemanager.storemanager.exception.StoreManagerException;
import com.storemanager.storemanager.product.model.Product;
import com.storemanager.storemanager.product.model.Source;
import com.storemanager.storemanager.product.model.ProductList;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

public class RimiProductPuller implements ProductPuller {

    private final String URL = "https://www.rimi.lv/e-veikals/lv/meklesana?query=%s";

    private String search;

    @Override
    public Source getSource() {
        return Source.RIMI;
    }

    @Override
    public ProductList pullProducts(String search) throws IOException {
        System.out.println("Pulling products from RIMI...");

        List<Product> products = new ArrayList<>();
        try {
            Document document = Jsoup.connect(String.format(URL, search)).get();
            Elements productGrid = document.getElementsByClass("product-grid");
            Elements listElements = productGrid.select("li.product-grid__item");

            for (Element listElement : listElements) {

                Elements imageWraper = listElement.select(".card__image-wrapper");
                Element imageElement = imageWraper.select("img").first();
                String imageLink = imageElement.absUrl("src");  //absolute URL on src

                //get productName and price
                Elements cardDetails = listElement.select(".card__details");
                String productName = cardDetails.select(".card__name").get(0).text();
                String pricePerKg = cardDetails.select(".card__price-per").get(0).text();
                String priceFirstPart = cardDetails.select(".price-tag").select("span").text();
                String priceSecondPart = cardDetails.select(".price-tag").select("sup").text();
                String price = priceFirstPart + "," + priceSecondPart;
                Product product = new Product();
                product.setId(UUID.randomUUID().toString());
                product.setSource(Source.RIMI);
                product.setImageLink(imageLink);
                product.setName(productName);
                product.setPrice(price);
                product.setPricePerKg(pricePerKg);
                products.add(product);
            }

        } catch (Exception e) {
            System.out.println("Failed to pull products from RIMI: " + e.getMessage());
            throw new StoreManagerException("Failed to pull products from RIMI: " + e.getMessage());
        }
        ProductList productList = new ProductList(products.stream().filter(Product::isValid).collect(Collectors.toList()));
        System.out.println("Finished pulling products from RIMI...");
        return productList;
    }

    @Override
    public void setSearch(String search) {
        this.search = search;
    }

    @Override
    public ProductList call() throws Exception {
        return pullProducts(this.search);
    }
}
