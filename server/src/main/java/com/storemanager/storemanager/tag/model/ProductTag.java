package com.storemanager.storemanager.tag.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.storemanager.storemanager.exception.StoreManagerException;
import com.storemanager.storemanager.product.model.Product;
import com.storemanager.storemanager.user.model.User;
import com.storemanager.storemanager.util.StoreManagerUtil;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Comparator;
import java.util.List;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
@Table(name = "product_tag")
public class ProductTag {

    @Id
    private String id;
    @Column(name = "tag_name")
    private String tagName;
    @ManyToMany(targetEntity = Product.class, fetch = FetchType.EAGER)
    @JoinTable(
            name = "product_tag_products",
            joinColumns = @JoinColumn(name = "product_tag_id"),
            inverseJoinColumns = @JoinColumn(name = "products_id")
    )
    private List<Product> products;
    @ManyToOne(targetEntity = User.class)
    private User user;

    public ProductTag(String tagName, List<Product> products) {
        this.tagName = tagName;
        this.products = products;
    }

    @JsonIgnore
    public Product getProductToBuy() {
        return products.stream()
                .min(Comparator.comparing(product -> StoreManagerUtil.convertPrice(product.getPricePerKg())))
                .orElseThrow(() -> new StoreManagerException("Failed to get the min priced product"));
    }
}
