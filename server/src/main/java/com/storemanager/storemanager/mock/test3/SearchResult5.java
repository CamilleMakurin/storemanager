package com.storemanager.storemanager.mock.test3;

import com.storemanager.storemanager.mock.MockProductSearchResult;
import com.storemanager.storemanager.product.model.Product;
import com.storemanager.storemanager.product.model.ProductList;
import com.storemanager.storemanager.product.model.Source;

import java.util.ArrayList;
import java.util.List;

public class SearchResult5 implements MockProductSearchResult {

    @Override
    public String getSearchString() {
        return "test3";
    }

    @Override
    public ProductList getProductList() {

        System.out.println("Calling mock product puller");
        List<Product> products = new ArrayList<>();
        Product product1 = new Product();
        product1.setId("200001");
        product1.setSource(Source.MOCK1);
        product1.setName("Mock product2_1");
        product1.setPricePerKg("1 eur/kg");
        product1.setPrice("1 eur");
        product1.setImageLink("https://rimibaltic-res.cloudinary.com/image/upload/b_white,c_limit,dpr_1.0,f_auto,q_auto:low,w_350/d_ecommerce:backend-fallback.png/MAT_270939_KGM_LV");
        products.add(product1);

        Product product2 = new Product();
        product2.setId("200002");
        product2.setSource(Source.MOCK1);
        product2.setName("Mock product2_2");
        product2.setPricePerKg("2 eur/kg");
        product2.setPrice("2 eur");
        product2.setImageLink("https://rimibaltic-res.cloudinary.com/image/upload/b_white,c_limit,dpr_1.0,f_auto,q_auto:low,w_350/d_ecommerce:backend-fallback.png/MAT_270939_KGM_LV");
        products.add(product2);

        Product product3 = new Product();
        product3.setId("200003");
        product3.setSource(Source.MOCK1);
        product3.setName("Mock product2_3");
        product3.setPricePerKg("3 eur/kg");
        product3.setPrice("3 eur");
        product3.setImageLink("https://rimibaltic-res.cloudinary.com/image/upload/b_white,c_limit,dpr_1.0,f_auto,q_auto:low,w_350/d_ecommerce:backend-fallback.png/MAT_270939_KGM_LV");
        products.add(product3);

        Product product4 = new Product();
        product4.setId("200004");
        product4.setSource(Source.MOCK1);
        product4.setName("Mock product2_4");
        product4.setPricePerKg("4 eur/kg");
        product4.setPrice("4 eur");
        product4.setImageLink("https://rimibaltic-res.cloudinary.com/image/upload/b_white,c_limit,dpr_1.0,f_auto,q_auto:low,w_350/d_ecommerce:backend-fallback.png/MAT_270939_KGM_LV");
        products.add(product4);

        Product product5 = new Product();
        product5.setId("200005");
        product5.setSource(Source.MOCK1);
        product5.setName("Mock product2_5");
        product5.setPricePerKg("5 eur/kg");
        product5.setPrice("5 eur");
        product5.setImageLink("https://rimibaltic-res.cloudinary.com/image/upload/b_white,c_limit,dpr_1.0,f_auto,q_auto:low,w_350/d_ecommerce:backend-fallback.png/MAT_270939_KGM_LV");
        products.add(product5);
        return new ProductList(products);
    }
}
