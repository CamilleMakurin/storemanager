package com.storemanager.storemanager.product.search;

import com.storemanager.storemanager.product.model.Source;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SearchStringParserTest {
    
    private SearchStringParser parser;

    @BeforeEach
    void setUp() {
        parser = new SearchStringParser();
    }

    @Test
    void constructor_plus() {
        ParsingResult parsingResult = parser.parse("abc+qwe");
        List<String> searchTokens = parsingResult.getSearchTokens();
        List<String> exclusions = parsingResult.getExclusions();
        assertEquals(2, searchTokens.size());
        assertTrue(searchTokens.contains("abc"));
        assertTrue(searchTokens.contains("qwe"));
        assertTrue(exclusions.isEmpty());
    }

    @Test
    void constructor_escapePlus() {
        ParsingResult parsingResult = parser.parse("abc/+qwe");
        List<String> searchTokens = parsingResult.getSearchTokens();
        List<String> exclusions = parsingResult.getExclusions();
        assertEquals(1, searchTokens.size());
        assertTrue(searchTokens.contains("abc+qwe"));
        assertTrue(exclusions.isEmpty());
    }

    @Test
    void constructor_minus() {
       ParsingResult parsingResult = parser.parse("abc-qwe");
        List<String> searchTokens = parsingResult.getSearchTokens();
        List<String> exclusions = parsingResult.getExclusions();
        assertEquals(1, searchTokens.size());
        assertTrue(searchTokens.contains("abc"));
        assertEquals(1, exclusions.size());
        assertTrue(exclusions.contains("qwe"));

    }

    @Test
    void constructor_escapeMinus() {
       ParsingResult parsingResult = parser.parse("abc/-qwe");
        List<String> searchTokens = parsingResult.getSearchTokens();
        List<String> exclusions = parsingResult.getExclusions();
        assertEquals(1, searchTokens.size());
        assertTrue(searchTokens.contains("abc-qwe"));
        assertTrue(exclusions.isEmpty());
    }

    @Test
    void constructor_PlusAndMinus() {
       ParsingResult parsingResult = parser.parse("abc+qwe-asdf");
        List<String> searchTokens = parsingResult.getSearchTokens();
        List<String> exclusions = parsingResult.getExclusions();
        assertEquals(2, searchTokens.size());
        assertTrue(searchTokens.contains("abc"));
        assertTrue(searchTokens.contains("qwe"));
        assertEquals(1, exclusions.size());
        assertTrue(exclusions.contains("asdf"));
    }

    @Test
    void constructor_PlusAndMinusAndEscapes() {
       ParsingResult parsingResult = parser.parse("abc+qwe-asdf/+uiop");
        List<String> searchTokens = parsingResult.getSearchTokens();
        List<String> exclusions = parsingResult.getExclusions();
        assertEquals(2, searchTokens.size());
        assertTrue(searchTokens.contains("abc"));
        assertTrue(searchTokens.contains("qwe"));
        assertEquals(1, exclusions.size());
        assertTrue(exclusions.contains("asdf+uiop"));
    }

    @Test
    void constructor_plusWithSpace() {
       ParsingResult parsingResult = parser.parse("abc +  qwe");
        List<String> searchTokens = parsingResult.getSearchTokens();
        List<String> exclusions = parsingResult.getExclusions();
        assertEquals(2, searchTokens.size());
        assertTrue(searchTokens.contains("abc"));
        assertTrue(searchTokens.contains("qwe"));
        assertTrue(exclusions.isEmpty());

    }

}