package com.storemanager.storemanager.product;

import com.storemanager.storemanager.exception.StoreManagerException;
import com.storemanager.storemanager.product.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public interface ProductRepository extends JpaRepository<Product, String> {

 List<Product> findByIdIn(List<String>ids);

}
