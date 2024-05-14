package com.storemanager.storemanager.mock;

import com.storemanager.storemanager.product.model.ProductList;
import com.storemanager.storemanager.product.model.Source;
import com.storemanager.storemanager.product.puller.ProductPuller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class MockProductPuller implements ProductPuller {

    private String search;
    private final Source source;
    private final List<MockProductSearchResult> mockSearchResults;

    public MockProductPuller(Source source, List<MockProductSearchResult> mockSearchResults) {
        this.source = source;
        this.mockSearchResults = mockSearchResults;
    }

    @Override
    public Source getSource() {
        return source;
    }

    @Override
    public ProductList pullProducts(String search) throws IOException {
        return mockSearchResults.stream()
                .filter(r -> r.getSearchString().equals(search))
                .map(MockProductSearchResult::getProductList).findAny()
                .orElse(new ProductList(new ArrayList<>()));
    }

    @Override
    public void setSearch(String search) {
        this.search = search;
    }

    @Override
    public ProductList call() throws Exception {
        return pullProducts(this.search);
    }
}
