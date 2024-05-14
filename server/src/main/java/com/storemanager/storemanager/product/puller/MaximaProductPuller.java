package com.storemanager.storemanager.product.puller;

import static java.util.Collections.emptyList;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.Node;
import org.jsoup.select.Elements;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.storemanager.storemanager.exception.StoreManagerException;
import com.storemanager.storemanager.product.model.Product;
import com.storemanager.storemanager.product.model.ProductList;
import com.storemanager.storemanager.product.model.Source;
import com.storemanager.storemanager.product.model.maxima.MaximaProduct;

@Component
@Profile("!ftest")
public class MaximaProductPuller implements ProductPuller {

    public static final String NOT_FOUND_VALUE = "NOT_FOUND";
    private final String BASE_URL = "https://www.barbora.lv";
    private final String SEARCH_URL = BASE_URL + "/meklet?q=%s";
    private String search;

    @Override
    public ProductList pullProducts(String search) throws IOException {
        System.out.println("Pulling products from MAXIMA...");
        List<Product> products = new ArrayList<>();
        int pageNumber = 1;
        String pageUrl = String.format(SEARCH_URL, search);
        while (pageUrl != null) {
            Document document = Jsoup.connect(pageUrl).get();
            List<Product> pageProducts = iterateDocumentPage(document, pageUrl);
            products.addAll(pageProducts);
            Optional<String> nextPageUrlOptional = findNextPagePresent(document, ++pageNumber);
            if (nextPageUrlOptional.isEmpty()) {
                break;
            }
            pageUrl = nextPageUrlOptional.get();
        }

        ProductList productList = new ProductList(
                products.stream()
                        .filter(Product::isValid)
                        .filter(p -> p.matchesSearch(search))
                        .collect(Collectors.toList())
        );

        System.out.println("Finished pulling products from MAXIMA...");
        return productList;
    }

    private Optional<String> findNextPagePresent(Document document, int pageNumber) {
        final String pageNumberString = String.valueOf(pageNumber);
        Elements paginationElements = document.getElementsByClass("pagination");
        if (paginationElements.isEmpty()) {
            return Optional.empty();
        }
        return paginationElements.get(0).select("a")
                .stream().filter(a -> !a.text().equals("«") && !a.text().equals("»"))
                .filter(a -> a.text().equals(pageNumberString))
                .findFirst()
                .map(element -> BASE_URL + element.attr("href"));
    }

    private List<Product> iterateDocumentPage(Document document, String pageUrl) {
        List<Product> pageProducts;
        try {
            Elements scripts = document.select("script");
            String searchResultScript = scripts.stream()
                    .map(this::getNodeWithSearchResult)
                    .filter(s -> !NOT_FOUND_VALUE.equals(s))
                    .findFirst().orElse(null);
            if (searchResultScript == null) {
                System.out.println("Failed to get script with search results for " + pageUrl);
                return emptyList();
            }
            ObjectMapper mapper = new ObjectMapper();
            searchResultScript = searchResultScript.replace(" window.b_productList = ", "");
            searchResultScript = searchResultScript.trim();
            searchResultScript = searchResultScript.substring(0, (searchResultScript.length() - 1));

            List<MaximaProduct> maximaProducts = mapper.readValue(searchResultScript, new TypeReference<List<MaximaProduct>>() {
            });
            pageProducts = maximaProducts.stream()
                    .map(this::mapToProduct)
                    .filter(Product::isValid)
                    .collect(Collectors.toList());

        } catch (Exception e) {
            System.out.println("Failed to pull products from MAXIMA: " + e.getMessage());
            throw new StoreManagerException("Failed to pull products from MAXIMA: " + e.getMessage());
        }
        return pageProducts;
    }

    private Product mapToProduct(MaximaProduct p) {
        Product product = new Product();
        product.setId(UUID.randomUUID().toString());
        product.setSource(Source.MAXIMA);
        product.setName(p.getTitle());
        product.setPrice(String.valueOf(p.getPrice()));
        product.setPricePerKg(String.valueOf(p.getComparative_unit_price()));
        product.setImageLink(p.getImage());
        return product;
    }

    private String getNodeWithSearchResult(Element s) {
        if (s.childNodeSize() == 1) {
            Node node = s.childNodes().get(0);
            if (node.toString().contains("window.b_productList")) {
                return node.toString();
            }
        }
        return NOT_FOUND_VALUE;
    }

    @Override
    public void setSearch(String search) {
        this.search = search;
    }

    @Override
    public ProductList call() throws Exception {
        return pullProducts(this.search);
    }

    @Override
    public Source getSource() {
        return Source.MAXIMA;
    }
}
