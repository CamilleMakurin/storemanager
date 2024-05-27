package com.storemanager.storemanager.shoppinglist;

import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.stream.Collectors;

import com.storemanager.storemanager.user.UserGroupService;
import com.storemanager.storemanager.user.model.User;
import com.storemanager.storemanager.user.model.UserGroup;
import com.storemanager.storemanager.user.token.UserTokenService;
import org.springframework.stereotype.Service;

import com.storemanager.storemanager.shoppinglist.model.ShoppingList;
import com.storemanager.storemanager.shoppinglist.model.ShoppingListStatus;
import com.storemanager.storemanager.tag.ProductTagService;
import com.storemanager.storemanager.tag.model.ProductTag;

@Service
public class ShoppingListService {

    private final ProductTagService productTagService;
    private final ShoppingListRepository shoppingListRepository;
    private final UserTokenService tokenService;
    private final ShoppingListUtil shoppingListUtil;
    private final UserGroupService userGroupService;

    public ShoppingListService(ProductTagService productTagService, ShoppingListRepository shoppingListRepository,
                               UserTokenService tokenService, ShoppingListUtil shoppingListUtil, UserGroupService userGroupService) {
        this.productTagService = productTagService;
        this.shoppingListRepository = shoppingListRepository;
        this.tokenService = tokenService;
        this.shoppingListUtil = shoppingListUtil;
        this.userGroupService = userGroupService;
    }

    public ShoppingList prepareShoppingList(String productTagsString, String token) {
        archivePreviousList(token);
        List<ProductTag> tags = productTagService.getTagsByTagName(shoppingListUtil.convertToList(productTagsString));
        ShoppingList shoppingList = new ShoppingList();
        shoppingList.setStatus(ShoppingListStatus.ACTIVE);
        shoppingList.setId(UUID.randomUUID().toString());
        shoppingList.setUser(tokenService.resolveUser(token));
        tags.stream()
                .map(ProductTag::getProductToBuy)
                .forEach(shoppingList::addProduct);
        shoppingListRepository.save(shoppingList);
        return shoppingList;
    }

    private void archivePreviousList(String token) {
        User user = tokenService.resolveUser(token);
        ShoppingList lastShoppingList = shoppingListRepository.findByStatusAndUserIdIn(ShoppingListStatus.ACTIVE,
                userGroupService.getGroupMemberIds(user));
        if (lastShoppingList != null) {
            lastShoppingList.setStatus(ShoppingListStatus.INACTIVE);
            shoppingListRepository.save(lastShoppingList);
        }
    }

    public ShoppingList getActiveShoppingList(String token) {
        User user = tokenService.resolveUser(token);
        return shoppingListRepository.findByStatusAndUserIdIn(ShoppingListStatus.ACTIVE,
                userGroupService.getGroupMemberIds(user));
    }

    public void executeShoppingList(String shoppingListId) {
        shoppingListRepository.findById(shoppingListId)
                .ifPresent(sl -> {
                    sl.setStatus(ShoppingListStatus.EXECUTED);
                    shoppingListRepository.save(sl);
                });
    }
}
