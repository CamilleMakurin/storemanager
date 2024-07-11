package com.storemanager.storemanager.product.puller.maxima;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class MaximaDocumentAccessor {

    public static final String EMPTY_HTML = """
            <html>
             <head></head>
             <body></body>
            </html>""";

    private static final int MAX_ATTEMPTS = 30;
    private static final int SLEEP_INTERVAL = 100;

    public Document getDocument(String pageUrl) throws IOException, InterruptedException {
        Document document;
        int atemmpt = 0;
        do {
            sleep(atemmpt);
            //System.out.println("get attempt of : " + pageUrl + " - " + atemmpt);
            document = Jsoup.connect(pageUrl).get();
            atemmpt++;
        } while (documentIsEmpty(document) && !attemptsEnded(atemmpt));
        return document;
    }

    private boolean attemptsEnded(int attempt) {
        return attempt >= MAX_ATTEMPTS;
    }

    private void sleep(int attempt) throws InterruptedException {
        Thread.sleep((long) attempt * SLEEP_INTERVAL);
    }

    private static boolean documentIsEmpty(Document document) {
        return document.toString().equals(EMPTY_HTML);
    }

}
