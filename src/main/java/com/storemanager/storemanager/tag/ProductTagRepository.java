package com.storemanager.storemanager.tag;

import com.storemanager.storemanager.exception.StoreManagerException;
import com.storemanager.storemanager.product.model.Source;
import com.storemanager.storemanager.product.model.Product;
import com.storemanager.storemanager.tag.model.ProductTag;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public interface ProductTagRepository extends JpaRepository<ProductTag, String> {

    List<ProductTag> findByTagsIn(List<String> tagNames);

}
