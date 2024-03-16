package com.storemanager.storemanager.product.puller;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.storemanager.storemanager.exception.StoreManagerException;
import com.storemanager.storemanager.product.model.Product;
import com.storemanager.storemanager.product.model.Source;
import com.storemanager.storemanager.product.model.ProductList;
import com.storemanager.storemanager.product.model.maxima.MaximaProduct;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.Node;
import org.jsoup.select.Elements;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class MaximaProductPuller implements ProductPuller {

    public static final String NOT_FOUND_VALUE = "NOT_FOUND";
    private final String URL = "https://www.barbora.lv/meklet?q=%s";
    private String search;

    @Override
    public ProductList pullProducts(String search) throws IOException {

        List<Product> products = new ArrayList<>();
        try {
            Document document = Jsoup.connect(String.format(URL, search)).get();
            //Elements scripts = document.select("script");
            //scripts.get(20).childNodes.get(0).toString();
            Elements scripts = document.select("script");
            String searchResultScript = scripts.stream()
                    .map(this::getNodeWithSeaarchResult)
                    .filter(s -> !NOT_FOUND_VALUE.equals(s))
                    .findFirst()
                    .orElseThrow(() -> new StoreManagerException("Failed to get script with search results"));
            ObjectMapper mapper = new ObjectMapper();

           searchResultScript = searchResultScript.replace(" window.b_productList = ", "");
            searchResultScript = searchResultScript.trim();
           searchResultScript = searchResultScript.substring(0, (searchResultScript.length()-1));

            List<MaximaProduct> maximaProducts = mapper.readValue(searchResultScript, new TypeReference<List<MaximaProduct>>() {
            });
            System.out.println("sdfad");
            maximaProducts.forEach(p->mapToProduct(products, p));

                   /* Product product = new Product();
                    product.setSource(Source.MAXIMA);
                    product.setName(productName);
                    product.setPrice(price);
                    product.setPricePerKg(pricePerKg);
                    product.setImageLink(imageLink);
                    products.add(product);*/
        } catch (Exception e) {
            System.out.println("Failed to pull products from MAXIMA: " + e.getMessage());
            throw new StoreManagerException("Failed to pull products from MAXIMA: " + e.getMessage());
        }

        return new ProductList(products);
    }

    private void mapToProduct(List<Product> products, MaximaProduct p) {
         Product product = new Product();
                    product.setSource(Source.MAXIMA);
                    product.setName(p.getTitle());
                    product.setPrice(String.valueOf(p.getPrice()));
                    product.setPricePerKg(String.valueOf(p.getComparative_unit_price()));
                    product.setImageLink(p.getImage());
                    products.add(product);
    }

    private String getNodeWithSeaarchResult(Element s) {
        if (s.childNodeSize()==1){
            Node node = s.childNodes().get(0);
            if (node.toString().contains("window.b_productList")){
                return node.toString();
            }
        }
         return NOT_FOUND_VALUE;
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
        return Source.MAXIMA;
    }
}
