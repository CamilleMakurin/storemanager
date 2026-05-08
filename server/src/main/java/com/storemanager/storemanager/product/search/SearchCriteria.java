package com.storemanager.storemanager.product.search;

import com.storemanager.storemanager.product.model.Source;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Data
public class SearchCriteria {

    private String searchString;
    private List<Source> sources;
    private int maxProductsPerSource;

    public SearchCriteria(String searchString, List<Source> sources, int maxProductsPerSource) {
        this.searchString = searchString;
        this.sources = sources;
        this.maxProductsPerSource = maxProductsPerSource;
    }

    public String getSearchString() {
        return searchString;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof SearchCriteria that)) return false;
        return getMaxProductsPerSource() == that.getMaxProductsPerSource()
                && Objects.equals(getSearchString(), that.getSearchString())
                && sourcesEqual(getSources(), that.getSources());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getSearchString(), getSources(), getMaxProductsPerSource());
    }

    private boolean sourcesEqual(List<Source> sources, List<Source> thatSources) {
        if (sources.size() != thatSources.size()) {
            return false;
        }
        for (Source source : sources) {
            if (!thatSources.contains(source)) {
                return false;
            }
        }
        return true;
    }
}
