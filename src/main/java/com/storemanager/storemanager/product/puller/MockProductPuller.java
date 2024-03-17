package com.storemanager.storemanager.product.puller;

import com.storemanager.storemanager.product.model.Product;
import com.storemanager.storemanager.product.model.Source;
import com.storemanager.storemanager.product.model.ProductList;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class MockProductPuller implements ProductPuller {

    private String search;


    @Override
    public Source getSource(){
        return Source.MOCK;
    }

    @Override
    public ProductList pullProducts(String search) throws IOException {
        System.out.println("Calling mock product puller");

        List<Product> products = new ArrayList<>();
        Product product1 = new Product();
        product1.setId("100001");
        product1.setSource(Source.MOCK);
        product1.setName("Mock product1");
        product1.setPricePerKg("1 eur/kg");
        product1.setPrice("1 eur");
        product1.setImageLink("https://kitcat.com.sg/wp-content/uploads/2020/06/4.-Mousse.jpg");
        products.add(product1);

        Product product2 = new Product();
        product2.setId("100002");
        product2.setSource(Source.MOCK);
        product2.setName("Mock product2");
        product2.setPricePerKg("1 eur/kg");
        product2.setPrice("1 eur");
        product2.setImageLink("https://kitcat.com.sg/wp-content/uploads/2020/06/4.-Mousse.jpg");
        products.add(product2);

        Product product3 = new Product();
        product3.setId("100003");
        product3.setSource(Source.MOCK);
        product3.setName("Mock product3");
        product3.setPricePerKg("1 eur/kg");
        product3.setPrice("1 eur");
        product3.setImageLink("https://kitcat.com.sg/wp-content/uploads/2020/06/4.-Mousse.jpg");
        products.add(product3);

        Product product4 = new Product();
        product4.setId("100004");
        product4.setSource(Source.MOCK);
        product4.setName("Mock product4");
        product4.setPricePerKg("1 eur/kg");
        product4.setPrice("1 eur");
        product4.setImageLink("https://kitcat.com.sg/wp-content/uploads/2020/06/4.-Mousse.jpg");
        products.add(product4);

        Product product5 = new Product();
        product5.setId("100005");
        product5.setSource(Source.MOCK);
        product5.setName("Mock product5");
        product5.setPricePerKg("1 eur/kg");
        product5.setPrice("1 eur");
        product5.setImageLink("https://kitcat.com.sg/wp-content/uploads/2020/06/4.-Mousse.jpg");
        products.add(product4);


        return new ProductList(products);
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
