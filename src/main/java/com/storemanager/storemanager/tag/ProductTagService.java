package com.storemanager.storemanager.tag;

import com.storemanager.storemanager.product.ProductRepository;
import com.storemanager.storemanager.product.model.Product;
import com.storemanager.storemanager.tag.model.ProductTag;
import com.storemanager.storemanager.tag.model.ProductTagDto;
import org.springframework.stereotype.Component;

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
     *
     * @param dto
     */
    public void createProductTag(ProductTagDto dto) {
        String tag = dto.getTags();
        //if tag exists  - update products, else create new tag
        ProductTag theTag = productTagRepository.findByTagName(tag);
        List<Product> newProducts = dto.getProducts();
        saveNewProducts(newProducts);

        if (theTag != null) {
            List<Product> currentProducts = theTag.getProducts();
            for (Product newProduct : newProducts) {
                if (!currentProducts.contains(newProduct)) {
                    currentProducts.add(newProduct);
                }
            }
            theTag.setProducts(currentProducts);
        } else {
            theTag = new ProductTag(
                    dto.getTags(),
                    newProducts
            );
            theTag.setId(UUID.randomUUID().toString());
        }
        productTagRepository.save(theTag);
    }

    private void saveNewProducts(List<Product> newProducts) {
        newProducts.stream()
                .filter(p -> !productRepository.existsById(p.getId()))
                .forEach(productRepository::save);
    }

    /*public void updateTag(ProductTagDto dto) {
        ProductTag tag = productTagRepository.getById(dto.getId());
        tag.setTags(getTags(dto));
        tag.setProducts(dto.getProducts());
    }*/

    public void removeTag(String id) {
        productTagRepository.deleteById(id);
    }

    public List<ProductTag> getTagsByTagName(List<String> tagNames) {
        return productTagRepository.findByTagNameIn(tagNames);
    }
}
