package com.storemanager.storemanager.product.puller.maxima;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.storemanager.storemanager.product.model.Product;
import com.storemanager.storemanager.product.model.Source;
import com.storemanager.storemanager.product.model.maxima.MaximaProduct;
import com.storemanager.storemanager.util.StoreManagerUtil;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.Node;
import org.jsoup.select.Elements;

import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

public class MaximaPageIterator {

    private final MaximaDocumentAccessor maximaDocumentAccessor;
    private ObjectMapper mapper = new ObjectMapper();

    public static final String NOT_FOUND_VALUE = "NOT_FOUND";

    public static final String FIELD_PRODUCT_LIST = "window.b_productList";
    public static final String TAG_SCRIPT = "script";

    private List<Product> result;

    public MaximaPageIterator(MaximaDocumentAccessor maximaDocumentAccessor) {
        this.result = Collections.emptyList();
        this.maximaDocumentAccessor = maximaDocumentAccessor;
    }

    public MaximaPageIterator iterateDocumentPage(String pageUrl) throws IOException, InterruptedException {
        Document document = maximaDocumentAccessor.getDocument(pageUrl);
        try {
            Elements scripts = document.select(TAG_SCRIPT);
            String searchResultScript = scripts.stream()
                    .map(this::getNodeWithSearchResult)
                    .filter(s -> !NOT_FOUND_VALUE.equals(s))
                    .findFirst().orElse(null);
            if (searchResultScript == null) {
                System.out.println("Failed to get script with search results for " + pageUrl);
                return this;
            }
            this.result = getMaximaProducts(searchResultScript).stream()
                    .map(this::mapToProduct)
                    .filter(Product::isValid)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            System.out.println("Failed to pull products from MAXIMA: " + e.getMessage());
            //throw new StoreManagerException("Failed to pull products from MAXIMA: " + e.getMessage());
            return this;
        }
        return this;
    }

    private List<MaximaProduct> getMaximaProducts(String searchResultScript) throws JsonProcessingException {
        searchResultScript = StoreManagerUtil.trimSearchResultScript(searchResultScript);
        return mapper.readValue(searchResultScript, new TypeReference<List<MaximaProduct>>() {
        });
    }

    private String getNodeWithSearchResult(Element s) {
        if (s.childNodeSize() == 1) {
            Node node = s.childNodes().get(0);
            if (node.toString().contains(FIELD_PRODUCT_LIST)) {
                return node.toString();
            }
        }
        return NOT_FOUND_VALUE;
    }

    private Product mapToProduct(MaximaProduct p) {
        return Product.builder()
                .id(UUID.randomUUID().toString())
                .name(p.getTitle())
                .price(String.valueOf(p.getPrice()))
                .source(Source.MAXIMA)
                .imageLink(p.getImage())
                .pricePerKg(String.valueOf(p.getComparative_unit_price()))
                .build();
    }

    public List<Product> getProducts() {
        return this.result;
    }

    public boolean hasResult() {
        return !result.isEmpty();
    }
}
