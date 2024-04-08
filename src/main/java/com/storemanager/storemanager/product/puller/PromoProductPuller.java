package com.storemanager.storemanager.product.puller;

import com.storemanager.storemanager.product.model.Product;
import com.storemanager.storemanager.product.model.ProductList;
import com.storemanager.storemanager.product.model.Source;
import com.storemanager.storemanager.product.model.promo.ProductPromo;
import com.storemanager.storemanager.product.model.promo.PromoApiResponse;
import lombok.Getter;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import java.io.IOException;
import java.util.UUID;
import java.util.stream.Collectors;

public class PromoProductPuller implements ProductPuller {
    @Getter
    private static final String API_URL_FORMAT = "https://m-lv-epromo.sanitex.org/api/v2/web_inventory/search?search=%s&count=1000&page=1";

    private String search;

    //GET PRODUCTS FROM PROMO API: https://m-lv-epromo.sanitex.org/api/v2/web_inventory/search?search=maize&count=1000&page=1
    public ProductList pullProducts(String search) throws IOException {
        System.out.println("Pulling products from PROMO...");

        //TODO: handle multiple pages
        RestTemplate restTemplate = new RestTemplate();
        String apiUrl = String.format(API_URL_FORMAT, search);
        HttpHeaders headers = new HttpHeaders();
        headers.add("Languages", "lv");
        HttpEntity<Void> requestEntity = new HttpEntity<>(headers);

        ResponseEntity<PromoApiResponse> response = restTemplate.exchange(
                apiUrl, HttpMethod.GET, requestEntity, PromoApiResponse.class);


        PromoApiResponse body = response.getBody();
        assert body != null;
        ProductList productList = new ProductList(body.getProducts()
                .stream()
                .map(this::mapToProduct)
                .filter(Product::isValid)
                .filter(p -> p.matchesSearch(search))
                .collect(Collectors.toList()));
        System.out.println("Finished pulling products from PROMO...");
        return productList;
    }

    private Product mapToProduct(ProductPromo productPromo) {
        Product product = new Product();
        product.setId(UUID.randomUUID().toString());
        product.setName(productPromo.getName());
        product.setPrice(String.valueOf(productPromo.getPrice()));
        product.setSource(Source.PROMO);
        product.setImageLink(productPromo.getImage());
        product.setPricePerKg(productPromo.getPriceCoefficient());
        return product;
    }

    @Override
    public void setSearch(String search) {
        this.search = search;
    }

    @Override
    public ProductList call() throws Exception {
        return pullProducts(this.search);
    }

    @Override
    public Source getSource() {
        return Source.PROMO;
    }
}
