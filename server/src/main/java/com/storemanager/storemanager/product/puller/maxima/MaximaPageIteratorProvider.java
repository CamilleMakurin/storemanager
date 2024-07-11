package com.storemanager.storemanager.product.puller.maxima;

import org.springframework.stereotype.Component;

import java.util.LinkedList;
import java.util.Queue;

@Component
public class MaximaPageIteratorProvider {

    private final MaximaDocumentAccessor maximaDocumentAccessor;

    public static final int NUMBER_OF_ITERATORS = 8;
    private Queue<MaximaPageIterator> pageIterators;

    public MaximaPageIteratorProvider(MaximaDocumentAccessor maximaDocumentAccessor) {
        this.maximaDocumentAccessor = maximaDocumentAccessor;
        this.pageIterators = new LinkedList<>();
        for (int i = 0; i < NUMBER_OF_ITERATORS; i++) {
            pageIterators.add(new MaximaPageIterator(maximaDocumentAccessor));
        }
    }

    public void returnIterator(MaximaPageIterator iterator) {
        pageIterators.offer(iterator);
    }

    public MaximaPageIterator getIterator() {
        MaximaPageIterator it = pageIterators.poll();
        return it;
    }
}
