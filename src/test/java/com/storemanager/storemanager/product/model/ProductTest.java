package com.storemanager.storemanager.product.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProductTest {

    @Test
    void isValid() {
    }

    @Test
    void matchesSearch_singleWord_true() {
        String maize = "maize";
        Product p = new Product();
        p.setName(maize);
        assertTrue(p.matchesSearch(maize));
    }

    @Test
    void matchesSearch_singleWord_camelCase_true() {
        String maize = "MaIzE";
        Product p = new Product();
        p.setName("maize");
        assertTrue(p.matchesSearch(maize));
    }

    @Test
    void matchesSearch_singleWord_false() {
        Product p = new Product();
        p.setName("maiznieks");
        assertFalse(p.matchesSearch("maize"));
    }

    @Test
    void matchesSearch_multiword_true() {
        Product p = new Product();
        p.setName("Rigas Maiznieks");
        assertTrue(p.matchesSearch("Rigas Maiznieks"));
    }

    @Test
    void matchesSearch_multiword_false() {
        Product p = new Product();
        p.setName("Rigas Maiznieks");
        assertFalse(p.matchesSearch("Rigas maize"));
    }
}