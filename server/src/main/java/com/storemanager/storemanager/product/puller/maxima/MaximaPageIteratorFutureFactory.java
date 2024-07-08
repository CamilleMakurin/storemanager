package com.storemanager.storemanager.product.puller.maxima;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadFactory;

@Component
public class MaximaPageIteratorFutureFactory {

    private static final int NUMBER_OF_THREADS = 8;
    private final String BASE_URL = "https://www.barbora.lv";
    private final String SEARCH_URL = BASE_URL + "/meklet?q=%s&page=%s";
    private final ExecutorService executor;
    private final MaximaPageIteratorProvider maximaPageIteratorProvider;

    public MaximaPageIteratorFutureFactory(MaximaPageIteratorProvider maximaPageIteratorProvider) {
        this.executor = getExecutor();
        this.maximaPageIteratorProvider = maximaPageIteratorProvider;
    }

    public List<Future<MaximaPageIterator>> launchSearchThreads(String search, int startPage) {
        List<Future<MaximaPageIterator>> futures = new ArrayList<>();
        for (int i = startPage; i <= startPage + NUMBER_OF_THREADS; i++) {
            final int pageNumber = i;
            MaximaPageIterator iterator = maximaPageIteratorProvider.getIterator();
            futures.add(executor.submit(() -> iterator.iterateDocumentPage(String.format(SEARCH_URL, search, pageNumber))));
        }
        return futures;
    }

    public void returnIterator(MaximaPageIterator iterator) {
        maximaPageIteratorProvider.returnIterator(iterator);
    }

    private ExecutorService getExecutor() {
        ThreadFactory virtualThreadFactory = Thread.ofVirtual().factory();
        return Executors.newFixedThreadPool(NUMBER_OF_THREADS, virtualThreadFactory);
    }
}
