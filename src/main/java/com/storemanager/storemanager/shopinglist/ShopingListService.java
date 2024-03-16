package com.storemanager.storemanager.shopinglist;

import com.storemanager.storemanager.product.ProductService;
import com.storemanager.storemanager.product.model.Product;
import com.storemanager.storemanager.product.model.Source;
import com.storemanager.storemanager.shopinglist.model.ShoppingList;
import com.storemanager.storemanager.tag.model.ProductTag;
import com.storemanager.storemanager.tag.ProductTagService;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ShopingListService {

    private final ProductTagService productTagService;
    private final ShoppingListRepository shoppingListRepository;


    public ShopingListService(ProductTagService productTagService, ShoppingListRepository shoppingListRepository) {
        this.productTagService = productTagService;
        this.shoppingListRepository = shoppingListRepository;
    }

    public ShoppingList prepareShoppingList(String productTagsString) {
        List<ProductTag> tags = productTagService.getTags(convertToList(productTagsString));
        ShoppingList shoppingList = new ShoppingList();
        tags.stream()
                .map(ProductTag::getProductToBuy)
                .forEach(shoppingList::addProduct);
        shoppingListRepository.setActiveShoppingList(shoppingList);
        return shoppingList;
    }

    public ShoppingList getActiveShoppingList() {
        //for debug
        ShoppingList shoppingList = new ShoppingList();
        for (int i = 0; i < 2; i++) {
            Product p = new Product();
            p.setName("maxima_test_" + i);
            p.setPricePerKg("124,332");
            p.setPrice("2,45");
            p.setSource(Source.MAXIMA);
            shoppingList.addProduct(p);
        }

        for (int i = 0; i < 3; i++) {
            Product p = new Product();
            p.setName("rimi_test_" + i);
            p.setPricePerKg("124,332");
            p.setPrice("2,45");
            p.setSource(Source.RIMI);
            shoppingList.addProduct(p);
        }
        ShoppingList activeShoppingList = shoppingListRepository.getActiveShoppingList();
        if (activeShoppingList == null || activeShoppingList.isEmpty()){
            return shoppingList;
        }
        return activeShoppingList;


        //return shoppingListRepository.getActiveShoppingList();
    }

    private List<String> convertToList(String productTagsString) {
        return Arrays.stream(productTagsString.split(","))
                .map(String::trim)
                .collect(Collectors.toList());
    }
}
