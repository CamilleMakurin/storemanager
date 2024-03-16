package com.storemanager.storemanager.tag;

import com.storemanager.storemanager.exception.StoreManagerException;
import com.storemanager.storemanager.product.model.Source;
import com.storemanager.storemanager.product.model.Product;
import com.storemanager.storemanager.tag.model.ProductTag;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

@Component
public class ProductTagRepository {
    //some static tags for testing
    private Map<String, ProductTag> tags = new HashMap<>();


    public ProductTagRepository( ) {
        ProductTag defaultOne = new ProductTag(
                Arrays.asList("сметана"),
                Arrays.asList(
                        new Product("Valmieras 20%", "1.45", "5.00", Source.MAXIMA),
                        new Product("Bisumuizs 20%", "2.55", "7.00", Source.RIMI),
                        new Product("Valmieras 20%", "1.45", "5.00", Source.PROMO))
        );

        ProductTag defaultTwo = new ProductTag(
                Arrays.asList("хлеб"),
                Arrays.asList(
                        new Product("Gardais", "1.45", "5.00", Source.RIMI),
                        new Product("Kungu ", "2.55", "7.00", Source.RIMI),
                        new Product("Lielkung", "1.45", "5.00", Source.PROMO))
        );

        ProductTag defaultThree = new ProductTag(
                Arrays.asList("кошачий песок"),
                Arrays.asList(
                        new Product("hzhzhzh", "1.45", "5.00", Source.RIMI),
                        new Product("sdfsdfdfd", "1.45", "5.00", Source.PROMO))
        );
        tags.put(defaultOne.getId(), defaultOne);
        tags.put(defaultTwo.getId(), defaultTwo);
        tags.put(defaultThree.getId(), defaultThree);
    }

    public Map<String, ProductTag> getTags() {
        return tags;
    }

    public ProductTag getByTag(String tag) {
        return tags.values().stream()
                .filter(pt -> pt.getTags()
                        .stream()
                        .anyMatch(t -> t.toUpperCase().contains(tag.toUpperCase())))
                .findAny()
                .orElseThrow(() -> new StoreManagerException("There is not product tag for: " + tag));
    }

    public void addTag(ProductTag productTag) {
        this.tags.put(productTag.getId(), productTag);
    }

    public ProductTag getById(String id) {
        return tags.get(id);
    }

    public void removeTag(String id) {
        tags.remove(id);
    }

}
