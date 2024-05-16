package com.storemanager.storemanager.mock.test2;

import com.storemanager.storemanager.mock.MockProductSearchResult;
import com.storemanager.storemanager.product.model.Product;
import com.storemanager.storemanager.product.model.ProductList;
import com.storemanager.storemanager.product.model.Source;

import java.util.ArrayList;
import java.util.List;

public class SearchResult2 implements MockProductSearchResult {

    @Override
    public String getSearchString() {
        return "test2";
    }

    @Override
    public ProductList getProductList() {

        System.out.println("Calling mock product puller");
        List<Product> products = new ArrayList<>();
        Product product1 = new Product();
        product1.setId("100001");
        product1.setSource(Source.MOCK1);
        product1.setName("Mock product1");
        product1.setPricePerKg("1 eur/kg");
        product1.setPrice("1 eur");
        product1.setImageLink("https://rimibaltic-res.cloudinary.com/image/upload/b_white,c_limit,dpr_1.0,f_auto,q_auto:low,w_350/d_ecommerce:backend-fallback.png/MAT_270939_KGM_LV");
        products.add(product1);


        return new ProductList(products);
    }
}
