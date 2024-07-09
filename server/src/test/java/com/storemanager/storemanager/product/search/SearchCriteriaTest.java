package com.storemanager.storemanager.product.search;

import com.storemanager.storemanager.product.model.Source;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

class SearchCriteriaTest {


    @Test
    void equals_true() {
        SearchCriteria scOne = new SearchCriteria("abc", List.of(Source.MAXIMA, Source.MEGO), 10);
        SearchCriteria scTwo = new SearchCriteria("abc", List.of(Source.MAXIMA, Source.MEGO), 10);
        assertEquals(scOne, scTwo);
        assertEquals(scTwo, scOne);
    }

    @Test
    void equals_false_differentSearchStrings() {
        SearchCriteria scOne = new SearchCriteria("abc", List.of(Source.MAXIMA, Source.MEGO), 10);
        SearchCriteria scTwo = new SearchCriteria("qwe", List.of(Source.MAXIMA, Source.MEGO), 10);
        assertNotEquals(scOne, scTwo);
        assertNotEquals(scTwo, scOne);
    }

    @Test
    void equals_false_differentSources() {
        SearchCriteria scOne = new SearchCriteria("abc", List.of(Source.MAXIMA, Source.MEGO), 10);
        SearchCriteria scTwo = new SearchCriteria("abc", List.of(Source.MAXIMA), 10);
        assertNotEquals(scOne, scTwo);
        assertNotEquals(scTwo, scOne);
    }

    @Test
    void equals_false_differentMaxCount() {
        SearchCriteria scOne = new SearchCriteria("abc", List.of(Source.MAXIMA, Source.MEGO), 10);
        SearchCriteria scTwo = new SearchCriteria("abc", List.of(Source.MAXIMA, Source.MEGO), 11);
        assertNotEquals(scOne, scTwo);
        assertNotEquals(scTwo, scOne);
    }
}