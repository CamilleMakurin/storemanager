package com.storemanager.storemanager.product.puller.rimi;

import com.storemanager.storemanager.product.model.Product;
import com.storemanager.storemanager.product.model.ProductList;
import com.storemanager.storemanager.product.model.Source;
import com.storemanager.storemanager.product.puller.ProductPuller;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

@Component
@Profile("!ftest")
public class RimiProductPuller implements ProductPuller {

    public static final String INITIAL_SEARCH_LIMIT = "5";

    private static final String BASE_URL = "https://www.rimi.lv/e-veikals/lv";
    private static final String SEARCH_URL = "/meklesana";
    private static final String CURRENT_PAGE_FILTER = "currentPage=%s";
    private static final String QUERY_FILTER = "query=%s";
    private static final String PAGE_SIZE_FILTER = "pageSize=" + INITIAL_SEARCH_LIMIT;
    public static final String SINGLE_PAGE_URL_FORMAT = BASE_URL + SEARCH_URL + "?" + CURRENT_PAGE_FILTER + "&" + PAGE_SIZE_FILTER + "&" + QUERY_FILTER;
    private static final String URL = BASE_URL + SEARCH_URL + "?" + PAGE_SIZE_FILTER + "&" + QUERY_FILTER;
    private ExecutorService executor;
    private String search;
    private final RimiPageIterator rimiPageIterator;
    private final RimiPageCounter rimiPageCounter;

    @Override
    public Source getSource() {
        return Source.RIMI;
    }

    public RimiProductPuller(RimiPageIterator rimiPageIterator, RimiPageCounter rimiPageCounter) {
        this.rimiPageCounter = rimiPageCounter;
        this.rimiPageIterator = rimiPageIterator;
        ThreadFactory virtualThreadFactory = Thread.ofVirtual().factory();
        this.executor = Executors.newFixedThreadPool(20, virtualThreadFactory);
    }

    /**
     * Method pulls products from RIMI e-store. Pull is executed in 2 phases.
     * In first phase number of pages with products is pulled from RIMI by executing search with limit of
     * 5 (INITIAL_SEARCH_LIMIT) products per page and number of pages is counted.
     * Then number of pages with 5 products is transformed into number of pages with 20 (ASYNC_PAGE_LIMIT) products using forumula:
     * (numberOfPagesWith5 * INITIAL_SEARCH_LIMIT) % ASYNC_PAGE_LIMIT) + 1
     * The result is passed to second phase where for each page number pulling is executed in async way using virtual thread pool with 10 threads.
     * Also every product on every page is processed in a separate virtual thread.
     *
     * @param search
     * @return
     * @throws IOException
     */

    @Override
    public ProductList pullProducts(String search) throws IOException {
        System.out.println("Pulling products from RIMI...");
        String initialPageUrl = String.format(URL, search);
        int numberOfPages = rimiPageCounter.getNumberOfPages(initialPageUrl);
        List<CompletableFuture<List<Product>>> futures = new ArrayList<>();
        for (int i = 1; i <= numberOfPages; i++) {
            final int pageNumber = i;
            futures.add(CompletableFuture.supplyAsync(() -> pullProductPage(pageNumber,search), executor));
        }
        ProductList productList = new ProductList();
        futures.forEach(f -> {
            try {
                productList.addProducts(new ProductList(f.get()));
            } catch (Exception e) {
                System.out.println("Failed to pull products from RIMI product page: " + e.getMessage());
            }
        });
        System.out.println("Finished pulling products from MAXIMA...");
        return productList;
    }

    private List<Product> pullProductPage(int pageNumber, String search) {
        try {
            String pageUrl = String.format(SINGLE_PAGE_URL_FORMAT, pageNumber, search);
            Document document = Jsoup.connect(String.format(pageUrl, search)).get();
            return rimiPageIterator.iteratePage(document);
        } catch (Exception e) {
            System.out.println("Failed to pull product from RIMI page: " + pageNumber + " " + e.getMessage());
        }
        return Collections.emptyList();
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
