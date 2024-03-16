package com.storemanager.storemanager.tag;

import com.storemanager.storemanager.product.ProductRepository;
import com.storemanager.storemanager.product.model.Product;
import com.storemanager.storemanager.tag.model.ProductTag;
import com.storemanager.storemanager.tag.model.ProductTagDto;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class ProductTagService {

    private final ProductTagRepository productTagRepository;
    private final ProductRepository productRepository;

    public ProductTagService(ProductTagRepository productTagRepository, ProductRepository productRepository) {
        this.productTagRepository = productTagRepository;
        this.productRepository = productRepository;
    }

    public List<ProductTag> getTags(List<String> tagStrings) {
        return tagStrings.stream()
                .map(productTagRepository::getByTag)
                .collect(Collectors.toList());
    }

    public void createProductTag(ProductTagDto dto) {

        productTagRepository.addTag(new ProductTag(
                getTags(dto),
                dto.getProducts()
        ));
    }

    public void updateTag(ProductTagDto dto) {
        ProductTag tag = productTagRepository.getById(dto.getId());
        tag.setTags(getTags(dto));
        tag.setProducts(dto.getProducts());
        //productTagRepository.
    }



    private List<String> getTags(ProductTagDto dto) {
        return Arrays.stream(dto.getTags().split(",")).collect(Collectors.toList());
    }

    public void removeTag(String id) {
      productTagRepository.removeTag(id);
    }
}
