package com.storemanager.storemanager.product.model;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class ProductTest {

    @Test
    void isValid() {
    }

    @Test
    public void matchesSearch_singleWord_true() {
        String productName = "maize";
        Product product = new Product();
        product.setName(productName);

        boolean searchMatches = product.matchesSearch(productName);

        assertThat(searchMatches).isTrue();
    }

    @Test
    public void matchesSearch_singleWord_camelCase_true() {
        String productName = "MaIzE";
        Product product = new Product();
        product.setName("maize");

        boolean searchMatches = product.matchesSearch(productName);

        assertThat(searchMatches).isTrue();
    }

    @Test
    public void matchesSearch_singleWord_false() {
        Product product = new Product();
        product.setName("maiznieks");

        boolean searchMatches = product.matchesSearch("maize");

        assertThat(searchMatches).isFalse();
    }

    @Test
    public void matchesSearch_multiword_true() {
        Product product = new Product();
        String productNameMultiWord = "Rigas Maiznieks";
        product.setName(productNameMultiWord);

        boolean searchMatches = product.matchesSearch(productNameMultiWord);

        assertThat(searchMatches).isTrue();
    }

    @Test
    public void matchesSearch_multiword_false() {
        Product product = new Product();
        product.setName("Rigas Maiznieks");

        boolean searchMatches = product.matchesSearch("Rigas maize");

        assertThat(searchMatches).isFalse();
    }
}