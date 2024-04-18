package com.storemanager.storemanager.product.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;

import static org.assertj.core.api.Assertions.assertThat;

public class ProductListTest {

    private ProductList productList;
    private Product product1;
    private Product product2;

    @BeforeEach
    public void setUp() {
        product1 = new Product();
        product2 = new Product();
        productList = new ProductList();
    }

    @Test
    public void addProducts_addTwoProducts() {
        ProductList anotherProductList = new ProductList(Arrays.asList(product1, product2));

        productList.addProducts(anotherProductList);

        assertThat(productList.size()).isEqualTo(2);
        assertThat(productList.getProducts().contains(product1)).isTrue();
        assertThat(productList.getProducts().contains(product2)).isTrue();
    }

    @Test
    public void isEmpty_newInstance_true() {
        boolean isEmpty = productList.isEmpty();

        assertThat(isEmpty).isTrue();
    }

    @Test
    public void isEmpty_returnsFalseAfterAddingProducts_true() {
        productList.addProducts(new ProductList(Collections.singletonList(product1)));

        boolean isEmpty = productList.isEmpty();

        assertThat(isEmpty).isFalse();
    }

    @Test
    public void size_returnsCorrectNumberOfProducts_twoRecords() {
        productList.addProducts(new ProductList(Arrays.asList(product1, product2)));

        int size = productList.size();

        assertThat(size).isEqualTo(2);
    }
}
