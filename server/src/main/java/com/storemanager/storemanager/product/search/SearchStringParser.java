package com.storemanager.storemanager.product.search;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class SearchStringParser {

    public ParsingResult parse(String searchString) {
        ParsingResult pr = new ParsingResult();
        String withEscapedSigns = searchString.replace("/+", "ESCAPED_PLUS").replace("/-", "ESCAPED_MINUS");
        String token = "";
        List<String> rawTokens = new ArrayList<>();
        for (char c : withEscapedSigns.toCharArray()) {
            if (c == '+' || c == '-') {
                rawTokens.add(token);
                token = "";
            }
            token = token + c;
        }
        rawTokens.add(token);
        rawTokens.stream().map(t -> t.replace("ESCAPED_MINUS", "-").replace("ESCAPED_PLUS", "+").trim())
                .forEach(t -> {
                    if (t.startsWith("-")) {
                        pr.addExclusion(t.substring(1).trim());
                    } else if (t.startsWith("+")) {
                        pr.addSearchToken(t.substring(1).trim());
                    } else {
                        pr.addSearchToken(t.trim());
                    }
                });
        return pr;
    }
}
