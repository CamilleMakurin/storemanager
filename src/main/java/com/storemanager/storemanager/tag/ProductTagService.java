package com.storemanager.storemanager.tag;

import com.storemanager.storemanager.product.ProductRepository;
import com.storemanager.storemanager.product.model.Product;
import com.storemanager.storemanager.tag.model.ProductTag;
import com.storemanager.storemanager.tag.model.ProductTagDto;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Component
public class ProductTagService {

    private final ProductTagRepository productTagRepository;
    private final ProductRepository productRepository;

    public ProductTagService(ProductTagRepository productTagRepository, ProductRepository productRepository) {
        this.productTagRepository = productTagRepository;
        this.productRepository = productRepository;
    }

    public List<ProductTag> getTags() {
       return productTagRepository.findAll();
    }

    /**
     * Method creates productTag and stores in DB. Before saving product tag saving, products have to be saved in DB
     * sice on FE they were returned from Cache
     * @param dto
     */
    public void createProductTag(ProductTagDto dto) {
        List<Product> products = dto.getProducts();
        products.forEach(productRepository::save);
        ProductTag productTag = new ProductTag(
                getTags(dto),
                products
        );
        productTag.setId(UUID.randomUUID().toString());
        productTagRepository.save(productTag);
        System.out.println("TAG CREATED: " + dto.getTags());
    }

    public void updateTag(ProductTagDto dto) {
        ProductTag tag = productTagRepository.getById(dto.getId());
        tag.setTags(getTags(dto));
        tag.setProducts(dto.getProducts());
    }

    private List<String> getTags(ProductTagDto dto) {
        return Arrays.stream(dto.getTags().split(",")).collect(Collectors.toList());
    }

    public void removeTag(String id) {
      productTagRepository.deleteById(id);
    }

    public List<ProductTag> getTagsByTagName(List<String> tagNames) {
        return productTagRepository.findByTagsIn(tagNames);
    }
}
