package com.storemanager.storemanager.tag;

import java.util.List;
import java.util.UUID;

import com.storemanager.storemanager.user.UserGroupService;
import com.storemanager.storemanager.user.model.User;
import com.storemanager.storemanager.user.token.UserTokenService;
import org.springframework.stereotype.Component;

import com.storemanager.storemanager.product.ProductRepository;
import com.storemanager.storemanager.product.model.Product;
import com.storemanager.storemanager.tag.model.ProductTag;
import com.storemanager.storemanager.tag.model.ProductTagDto;

@Component
public class ProductTagService {

    private final ProductTagRepository productTagRepository;
    private final ProductRepository productRepository;
    private final UserTokenService tokenService;
    private final UserGroupService userGroupService;

    public ProductTagService(ProductTagRepository productTagRepository, ProductRepository productRepository,
                             UserTokenService tokenService, UserGroupService userGroupService) {
        this.productTagRepository = productTagRepository;
        this.productRepository = productRepository;
        this.tokenService = tokenService;
        this.userGroupService = userGroupService;
    }

    public List<ProductTag> getTags(String token) {
        return productTagRepository.findByUserIdIn(userGroupService.getGroupMemberIds(tokenService.resolveUser(token)));
    }

    /**
     * Method creates productTag and stores in DB. Before saving product tag saving, products have to be saved in DB
     * sice on FE they were returned from Cache
     *
     * @param dto
     */
    public void createProductTag(ProductTagDto dto, String token) {
        User user = tokenService.resolveUser(token);
        String tag = dto.getTags();
        //if tag exists  - update products, else create new tag
        ProductTag theTag = productTagRepository.findByTagNameAndUserIdIn(tag, userGroupService.getGroupMemberIds(user));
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
            theTag.setUser(user);
        }
        productTagRepository.save(theTag);
    }

    private void saveNewProducts(List<Product> newProducts) {
        newProducts.stream()
                .filter(p -> !productRepository.existsById(p.getId()))
                .forEach(productRepository::save);
    }

    public void removeTag(String id) {
        productTagRepository.deleteById(id);
    }

    public List<ProductTag> getTagsByTagName(List<String> tagNames) {
        return productTagRepository.findByTagNameIn(tagNames);
    }
}
