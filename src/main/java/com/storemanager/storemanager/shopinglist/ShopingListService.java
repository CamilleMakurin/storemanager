package com.storemanager.storemanager.shopinglist;

import com.storemanager.storemanager.product.model.Product;
import com.storemanager.storemanager.product.model.Source;
import com.storemanager.storemanager.shopinglist.model.ShoppingList;
import com.storemanager.storemanager.shopinglist.model.ShoppingListStatus;
import com.storemanager.storemanager.tag.model.ProductTag;
import com.storemanager.storemanager.tag.ProductTagService;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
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
        archivePreviousList();
        List<ProductTag> tags = productTagService.getTagsByTagName(convertToList(productTagsString));
        ShoppingList shoppingList = new ShoppingList();
        shoppingList.setStatus(ShoppingListStatus.ACTIVE);
        shoppingList.setId(UUID.randomUUID().toString());
        tags.stream()
                .map(ProductTag::getProductToBuy)
                .forEach(shoppingList::addProduct);
        shoppingListRepository.save(shoppingList);
        return shoppingList;
    }

    private void archivePreviousList() {
        ShoppingList lastShoppingList = shoppingListRepository.findByStatus(ShoppingListStatus.ACTIVE);
        if (lastShoppingList != null) {
            lastShoppingList.setStatus(ShoppingListStatus.INACTIVE);
            shoppingListRepository.save(lastShoppingList);
        }
    }

    public ShoppingList getActiveShoppingList() {
        return shoppingListRepository.findByStatus(ShoppingListStatus.ACTIVE);
    }

    private List<String> convertToList(String productTagsString) {
        return Arrays.stream(productTagsString.split(","))
                .map(String::trim)
                .collect(Collectors.toList());
    }

    public void archiveShoppingList(String shoppingListId) {
        shoppingListRepository.findById(shoppingListId)
                .ifPresent(sl -> {
                    sl.setStatus(ShoppingListStatus.EXECUTED);
                    shoppingListRepository.save(sl);
                });
    }
}
