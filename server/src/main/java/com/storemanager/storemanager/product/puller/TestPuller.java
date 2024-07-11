package com.storemanager.storemanager.product.puller;

import com.storemanager.storemanager.product.model.ProductList;
import com.storemanager.storemanager.product.puller.maxima.MaximaDocumentAccessor;
import com.storemanager.storemanager.product.puller.maxima.MaximaProductPuller;
import com.storemanager.storemanager.product.puller.maxima.MaximaPageIteratorFutureFactory;
import com.storemanager.storemanager.product.puller.maxima.MaximaPageIteratorProvider;
import com.storemanager.storemanager.product.puller.promo.PromoProductPuller;
import com.storemanager.storemanager.product.puller.rimi.ProductMapper;
import com.storemanager.storemanager.product.puller.rimi.RimiPageCounter;
import com.storemanager.storemanager.product.puller.rimi.RimiPageIterator;
import com.storemanager.storemanager.product.puller.rimi.RimiProductPuller;
import org.springframework.web.client.RestTemplate;

import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


/**
 * Executable class to do puller quick testing and debug
 */
public class TestPuller {

    public static void main(String[] args) throws IOException {
        RimiProductPuller puller1 = new RimiProductPuller(new RimiPageIterator(new ProductMapper()),new RimiPageCounter());
        MaximaProductPuller puller2 = getMaximaProductPuller();
        PromoProductPuller puller3 = new PromoProductPuller(new RestTemplate());
       //List<ProductPuller> p = List.of(puller2);
        List<ProductPuller> p = List.of(puller1, puller2, puller3);
        List<String> messages = new ArrayList<>();

        p.forEach(puller -> {
            try {
                pull(puller, messages);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });
        messages.forEach(System.out::println);
    }

    private static MaximaProductPuller getMaximaProductPuller() {
        MaximaDocumentAccessor maximaDocumentAccessor = new MaximaDocumentAccessor();
        MaximaPageIteratorProvider maximaPageIteratorProvider = new MaximaPageIteratorProvider(maximaDocumentAccessor);
        MaximaPageIteratorFutureFactory maximaPageIteratorFutureFactory = new MaximaPageIteratorFutureFactory(maximaPageIteratorProvider);
        return new MaximaProductPuller(maximaPageIteratorFutureFactory, maximaDocumentAccessor);
    }

    private static void pull(ProductPuller puller, List<String> messages) throws IOException {
        LocalDateTime start = LocalDateTime.now();
        ProductList productList = puller.pullProducts("piens");
        LocalDateTime finish = LocalDateTime.now();
        messages.add(puller.getClass() + "- start: " + start + " finish: " + finish + " dif: " + Duration.between(start, finish).toSeconds() + " size: " + productList.getProducts().size());
    }
}
