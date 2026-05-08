package com.storemanager.storemanager.product.search;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class ParsingResult {

    private List<String> searchTokens = new ArrayList<>();
    private List<String>exclusions = new ArrayList<>();

    public void addSearchToken(String token){
        searchTokens.add(token);
    }

    public void addExclusion(String exclusion){
        exclusions.add(exclusion);
    }
}
