package com.storemanager.storemanager.util_test;

import static java.util.List.of;
import static java.util.UUID.randomUUID;
import static org.apache.commons.lang3.RandomStringUtils.randomAlphanumeric;
import static org.apache.commons.rng.simple.RandomSource.XO_RO_SHI_RO_128_PP;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.rng.UniformRandomProvider;

import com.storemanager.storemanager.product.model.Product;
import com.storemanager.storemanager.product.model.Source;
import com.storemanager.storemanager.tag.model.ProductTag;
import com.storemanager.storemanager.tag.model.ProductTagDto;

public class ProductUtils {
    private static final UniformRandomProvider rng = XO_RO_SHI_RO_128_PP.create();

    public static Product createMockProduct() {
        return Product.builder()
                .id(randomUUID().toString())
                .name(randomAlphanumeric(1, 10))
                .price(String.valueOf(GenericUtils.getRandomPrice(1.0, 100.0)))
                .pricePerKg(String.valueOf(GenericUtils.getRandomPrice(1.0, 100.0)))
                .imageLink(randomAlphanumeric(10, 20))
                .source(getRandomSource())
                .build();
    }

    public static ProductTag createMockProductTag(int productsAmount) {
        List<Product> products = new ArrayList<>();
        for (int i = 0; i < productsAmount; i++) {
            products.add(createMockProduct());
        }
        ProductTag productTag = createMockProductTag();
        productTag.setProducts(products);
        return productTag;
    }

    public static ProductTag createMockProductTag() {
        return ProductTag.builder()
                .id(randomUUID().toString())
                .tagName(randomAlphanumeric(1, 10))
                .products(of())
                .build();
    }
    public static ProductTagDto createMockProductTagDto() {
        return ProductTagDto.builder()
                .id(randomUUID().toString())
                .tags(randomAlphanumeric(1, 10))
                .products(of())
                .build();
    }

    private static Source getRandomSource() {
        Source[] sources = Source.values();
        int randomIndex = rng.nextInt(0, sources.length);
        return sources[randomIndex];
    }
}
