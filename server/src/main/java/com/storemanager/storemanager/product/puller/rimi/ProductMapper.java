package com.storemanager.storemanager.product.puller.rimi;

import com.storemanager.storemanager.product.model.Product;
import com.storemanager.storemanager.product.model.Source;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class ProductMapper {

    public Product mapElementToProduct(Element element) {
        Elements imageWraper = element.select(".card__image-wrapper");
        Element imageElement = imageWraper.select("img").first();
        String imageLink = imageElement.absUrl("src");  //absolute URL on src
        //get productName and price
        Elements cardDetails = element.select(".card__details");
        String productName = cardDetails.select(".card__name").get(0).text();
        String pricePerKg = cardDetails.select(".card__price-per").get(0).text();
        String priceFirstPart = cardDetails.select(".price-tag").select("span").text();
        String priceSecondPart = cardDetails.select(".price-tag").select("sup").text();
        String price = priceFirstPart + "," + priceSecondPart;

        return Product.builder()
                .id(UUID.randomUUID().toString())
                .name(productName)
                .price(price)
                .source(Source.RIMI)
                .imageLink(imageLink)
                .pricePerKg(pricePerKg)
                .build();
    }

}
