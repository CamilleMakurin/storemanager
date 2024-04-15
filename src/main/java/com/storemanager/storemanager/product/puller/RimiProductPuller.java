package com.storemanager.storemanager.product.puller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.Node;
import org.jsoup.select.Elements;
import org.springframework.stereotype.Component;

import com.storemanager.storemanager.exception.StoreManagerException;
import com.storemanager.storemanager.product.model.Product;
import com.storemanager.storemanager.product.model.ProductList;
import com.storemanager.storemanager.product.model.Source;

@Component
public class RimiProductPuller implements ProductPuller {

    private final String BASE_URL = "https://www.rimi.lv/e-veikals/lv";
    private final String SEARCH_URL = "/meklesana";
    private final String CURRENT_PAGE_FILTER = "currentPage=%s";
    private final String QUERY_FILTER = "query=%s";
    private final String PAGE_SIZE_FILTER = "pageSize=100";
    private final String URL = BASE_URL + SEARCH_URL + "?" + PAGE_SIZE_FILTER + "&" + QUERY_FILTER;

    private String search;

    @Override
    public Source getSource() {
        return Source.RIMI;
    }

    @Override
    public ProductList pullProducts(String search) throws IOException {
        System.out.println("Pulling products from RIMI...");
        if (search.isEmpty()) {
            throw new StoreManagerException("Failed to pull products from RIMI: Empty Search String");
        }
        List<Product> products = new ArrayList<>();
        String initialPageUrl = String.format(URL, search);
        try {
            Document document = Jsoup.connect(initialPageUrl).get();
            if (isNoProductsFound(document)) {
                return new ProductList(new ArrayList<>());
            }
            int numberOfPages = getNumberOfPages(document);
            //get products from first page
            products.addAll(iteratePage(document));
            //get products from rest of the pages if present
            int nextPageNumber = 2;
            while (nextPageNumber <= numberOfPages) {
                String pageUrl = String.format(
                        BASE_URL + SEARCH_URL + "?" + CURRENT_PAGE_FILTER + "&" + PAGE_SIZE_FILTER + "&" + QUERY_FILTER, nextPageNumber,
                        search);
                document = Jsoup.connect(String.format(pageUrl, search)).get();
                products.addAll(iteratePage(document));
                nextPageNumber++;
            }

        } catch (Exception e) {
            System.out.println("Failed to pull products from RIMI: " + e.getMessage());
            throw new StoreManagerException("Failed to pull products from RIMI: " + e.getMessage());
        }
        ProductList productList = new ProductList(
                products.stream()
                        .filter(Product::isValid)
                        .filter(p -> p.matchesSearch(search))
                        .collect(Collectors.toList())
        );
        System.out.println("Finished pulling products from RIMI...");
        return productList;
    }

    private boolean isNoProductsFound(Document document) {
        try {
            Elements error = document.getElementsByClass("error-page__heading");
            return error != null && !error.isEmpty();
        } catch (Exception e) {
            return true;
        }
    }

    private List<Product> iteratePage(Document document) {
        List<Product> products = new ArrayList<>();
        Elements productGrid = document.getElementsByClass("product-grid");
        Elements listElements = productGrid.select("li.product-grid__item");

        for (Element listElement : listElements) {

            Elements imageWraper = listElement.select(".card__image-wrapper");
            Element imageElement = imageWraper.select("img").first();
            String imageLink = imageElement.absUrl("src");  //absolute URL on src

            //get productName and price
            Elements cardDetails = listElement.select(".card__details");
            String productName = cardDetails.select(".card__name").get(0).text();
            String pricePerKg = cardDetails.select(".card__price-per").get(0).text();
            String priceFirstPart = cardDetails.select(".price-tag").select("span").text();
            String priceSecondPart = cardDetails.select(".price-tag").select("sup").text();
            String price = priceFirstPart + "," + priceSecondPart;
            Product product = new Product();
            product.setId(UUID.randomUUID().toString());
            product.setSource(Source.RIMI);
            product.setImageLink(imageLink);
            product.setName(productName);
            product.setPrice(price);
            product.setPricePerKg(pricePerKg);
            products.add(product);
        }
        return products;
    }

    private int getNumberOfPages(Document document) {
        try {
            Elements paginationElements = document.getElementsByClass("pagination");
            Element element = paginationElements.get(0);
            if (element.childNodes().size() == 1) {
                return 1;
            }
            List<Node> pageItems = element.childNodes().get(1).childNodes();
            //size 15 can be if total page number > 9 (max number of pages that are shown without "..." element)
            //check that element 9 is "..."
            int result = 1;
            if (pageItems.size() == 15 && pageItems.get(9).childNodes().get(0).childNodes().get(0).toString().equals("...")) {
                //element 11 should have last page index
                String lastPageNumberStr = pageItems.get(11).childNodes().get(0).childNodes().get(0).toString();
                result = Integer.parseInt(lastPageNumberStr);

            } else {
                //the number of elements is from 9 to 1
                int lastElementIndex = pageItems.size() - 4;
                if (lastElementIndex < 3) {
                    throw new StoreManagerException("Invalid lastElemenxt index: " + lastElementIndex);
                }
                return switch (lastElementIndex) {
                    case 5 -> 2;
                    case 7 -> 3;
                    case 9 -> 4;
                    case 11 -> 5;
                    case 13 -> 6;
                    case 15 -> 7;
                    case 17 -> 8;
                    case 19 -> 9;
                    default -> throw new StoreManagerException("Failed to get number of pages by last element index: " + lastElementIndex);
                };
            }
            return result;
        } catch (Exception e) {
            System.out.println("Failed to get number of pages of search results for RIMI puller " + e.getMessage());
            throw new StoreManagerException("Failed to get number of pages of search results for RIMI puller ",
                    e);//TODO: or just return 1??
        }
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
