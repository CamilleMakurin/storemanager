package com.storemanager.storemanager.product.puller.rimi;

import com.storemanager.storemanager.product.model.Product;
import org.jsoup.nodes.Document;
import org.jsoup.select.Elements;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

@Component
public class RimiPageIterator {
    private ExecutorService pageExecutor;
    private final ProductMapper productMapper;

    public RimiPageIterator(ProductMapper productMapper) {
        this.productMapper = productMapper;
        this.pageExecutor = Executors.newVirtualThreadPerTaskExecutor();
    }

    public List<Product> iteratePage(Document document) {
        List<Product> products = new ArrayList<>();
        Elements productGrid = document.getElementsByClass("product-grid");
        Elements listElements = productGrid.select("li.product-grid__item");
       /* listElements.stream().map(e -> pageExecutor.submit(() -> productMapper.mapElementToProduct(e)))
                .map(this::getProduct)
                .filter(Objects::nonNull)
                .forEach(products::add);*/

        listElements.stream().map(e  -> productMapper.mapElementToProduct(e))
                .filter(Objects::nonNull)
                .forEach(products::add);

        return products;
    }

    private Product getProduct(Future<Product> f) {
        try {
            return f.get();
        } catch (Exception e) {
            System.out.println("Failed to get product: " + e.getMessage());
        }
        return null;
    }
}
