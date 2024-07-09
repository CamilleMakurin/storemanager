package com.storemanager.storemanager.product.puller.rimi;

import com.storemanager.storemanager.exception.StoreManagerException;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.Node;
import org.jsoup.select.Elements;
import org.springframework.stereotype.Component;

import java.util.List;

import static com.storemanager.storemanager.product.puller.rimi.RimiProductPuller.INITIAL_SEARCH_LIMIT;

@Component
public class RimiPageCounter {
    private static final int ASYNC_PAGE_LIMIT = 100;

    public int getNumberOfPages(String initialPageUrl) {
        try {
            Document document = Jsoup.connect(initialPageUrl).get();
            if (isNoProductsFound(document)) {
                return 0;
            }
            int numberOfPages = getNumberOfPages(document);
            return (numberOfPages * Integer.parseInt(INITIAL_SEARCH_LIMIT) / ASYNC_PAGE_LIMIT) + 1;
        } catch (Exception e) {
            System.out.println("Failed to perform initial product pull for RIMI puller: " + e.getMessage());
            return 0;
        }
    }

    private boolean isNoProductsFound(Document document) {
        try {
            Elements error = document.getElementsByClass("error-page__heading");
            return error != null && !error.isEmpty();
        } catch (Exception e) {
            return true;
        }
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
                    throw new StoreManagerException("Invalid lastElement index: " + lastElementIndex);
                }
                return 2 + ((lastElementIndex - 5) / 2);
            }
            return result;
        } catch (Exception e) {
            System.out.println("Failed to get number of pages of search results for RIMI puller " + e.getMessage());
            throw new StoreManagerException("Failed to get number of pages of search results for RIMI puller ",
                    e);//TODO: or just return 1??
        }
    }
}
