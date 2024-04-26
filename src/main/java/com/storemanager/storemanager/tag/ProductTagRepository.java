package com.storemanager.storemanager.tag;

import com.storemanager.storemanager.tag.model.ProductTag;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductTagRepository extends JpaRepository<ProductTag, String> {

    List<ProductTag> findByTagNameIn(List<String> tagNames);

    List<ProductTag> findByUserId(String id);

    ProductTag findByTagNameAndUserId(String tag, String userId);

    void deleteByIdAndUserId(String id, String userId);
}
