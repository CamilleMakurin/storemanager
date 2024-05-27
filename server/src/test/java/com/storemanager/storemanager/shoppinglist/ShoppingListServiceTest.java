package com.storemanager.storemanager.shoppinglist;

import static com.storemanager.storemanager.shoppinglist.model.ShoppingListStatus.ACTIVE;
import static java.util.Collections.emptyList;
import static java.util.List.of;
import static java.util.UUID.randomUUID;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.any;
import static org.mockito.Mockito.anyList;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static com.storemanager.storemanager.util_test.ProductUtils.createMockProduct;
import static com.storemanager.storemanager.util_test.ProductUtils.createMockProductTag;

import java.util.List;
import java.util.Optional;

import com.storemanager.storemanager.user.UserGroupService;
import com.storemanager.storemanager.user.model.User;
import com.storemanager.storemanager.user.token.UserTokenService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.storemanager.storemanager.product.model.Product;
import com.storemanager.storemanager.shoppinglist.model.ShoppingList;
import com.storemanager.storemanager.shoppinglist.model.ShoppingListStatus;
import com.storemanager.storemanager.tag.ProductTagService;
import com.storemanager.storemanager.tag.model.ProductTag;

@ExtendWith(MockitoExtension.class)
class ShoppingListServiceTest {

    @Mock
    private ProductTagService productTagService;

    @Mock
    private UserGroupService userGroupService;

    @Mock
    private ShoppingListRepository shoppingListRepository;

    @Mock
    private UserTokenService tokenService;

    @Mock
    private ShoppingListUtil shoppingListUtil;

    @InjectMocks
    private ShoppingListService shoppingListService;


    private User user;
    private String token = "userToken";
    private String userId = "userId";

    @BeforeEach
    void setUp() {
        user = new User();
        user.setId(userId);
    }

    @Test
    void prepareShoppingList_success() {
        String productTagsString = "tag1, tag2, tag3";
        ProductTag productTag1 = createMockProductTag();
        ProductTag productTag2 = createMockProductTag();
        ProductTag productTag3 = createMockProductTag();
        Product product1 = createMockProduct();
        Product product2 = createMockProduct();
        Product product3 = createMockProduct();
        Product product4 = createMockProduct();
        Product product5 = createMockProduct();
        Product product6 = createMockProduct();
        product1.setPricePerKg("10");
        product2.setPricePerKg("11");
        product3.setPricePerKg("12.00");
        product4.setPricePerKg("11.00");
        product5.setPricePerKg("10");
        product6.setPricePerKg("10");
        productTag1.setProducts(of(product1, product2));
        productTag2.setProducts(of(product3, product4));
        productTag3.setProducts(of(product5, product6));
        List<ProductTag> tags = of(productTag1, productTag2, productTag3);
        when(tokenService.resolveUser(any())).thenReturn(user);
        when(userGroupService.getGroupMemberIds(user)).thenReturn(List.of(user.getId()));
        when(productTagService.getTagsByTagName(anyList())).thenReturn(tags);
        when(shoppingListRepository.save(any(ShoppingList.class))).thenReturn(new ShoppingList());

        ShoppingList result = shoppingListService.prepareShoppingList(productTagsString, token);

        assertThat(result).isNotNull();
        assertThat(result.getStatus()).isEqualTo(ACTIVE);
        assertThat(result.getProducts()).hasSize(3);
        assertThat(result.getProducts().get(0)).isEqualTo(productTag1.getProducts().get(0));
        assertThat(result.getProducts().get(1)).isEqualTo(productTag2.getProducts().get(1));
        assertThat(result.getProducts().get(2)).isEqualTo(productTag3.getProducts().get(0));
        verify(productTagService).getTagsByTagName(anyList());
        verify(shoppingListRepository).save(any(ShoppingList.class));
    }

    @Test
    void prepareShoppingList_emptyProductTagsString() {
        String productTagsString = "";
        when(tokenService.resolveUser(any())).thenReturn(user);
        when(userGroupService.getGroupMemberIds(user)).thenReturn(List.of(user.getId()));
        when(productTagService.getTagsByTagName(anyList())).thenReturn(emptyList());
        when(shoppingListRepository.save(any(ShoppingList.class))).thenReturn(new ShoppingList());

        ShoppingList result = shoppingListService.prepareShoppingList(productTagsString, token);

        assertThat(result).isNotNull();
        assertThat(result.getStatus()).isEqualTo(ACTIVE);
        assertThat(result.getProducts()).isEmpty();
        verify(productTagService).getTagsByTagName(anyList());
        verify(shoppingListRepository).save(any(ShoppingList.class));
    }

    @Test
    void prepareShoppingList_invalidTags() {
        String productTagsString = "invalidTag1, invalidTag2";
        when(tokenService.resolveUser(any())).thenReturn(user);
        when(userGroupService.getGroupMemberIds(user)).thenReturn(List.of(user.getId()));
        when(productTagService.getTagsByTagName(anyList())).thenReturn(emptyList());
        when(shoppingListRepository.save(any(ShoppingList.class))).thenReturn(new ShoppingList());

        ShoppingList result = shoppingListService.prepareShoppingList(productTagsString, token);

        assertThat(result).isNotNull();
        assertThat(result.getStatus()).isEqualTo(ACTIVE);
        assertThat(result.getProducts()).isEmpty();
        verify(productTagService).getTagsByTagName(anyList());
        verify(shoppingListRepository).save(any(ShoppingList.class));
    }

    @Test
    void getActiveShoppingList_success() {
        ShoppingList expectedShoppingList = new ShoppingList();
        when(tokenService.resolveUser(any())).thenReturn(user);
        when(userGroupService.getGroupMemberIds(user)).thenReturn(List.of(user.getId()));
        when(shoppingListRepository.findByStatusAndUserIdIn(ACTIVE, List.of(userId))).thenReturn(expectedShoppingList);

        ShoppingList result = shoppingListService.getActiveShoppingList(token);

        assertThat(result).isEqualTo(expectedShoppingList);
        verify(shoppingListRepository).findByStatusAndUserIdIn(ACTIVE, List.of(userId));
    }

    @Test
    void getActiveShoppingList_noActiveList() {
        when(tokenService.resolveUser(any())).thenReturn(user);
        when(userGroupService.getGroupMemberIds(user)).thenReturn(List.of(user.getId()));
        when(shoppingListRepository.findByStatusAndUserIdIn(ACTIVE, List.of(userId))).thenReturn(null);

        ShoppingList result = shoppingListService.getActiveShoppingList(token);

        assertThat(result).isNull();
        verify(shoppingListRepository).findByStatusAndUserIdIn(ACTIVE, List.of(userId));
    }

    @Test
    void archiveShoppingList_success() {
        String shoppingListId = randomUUID().toString();
        ShoppingList shoppingListToArchive = new ShoppingList();
        shoppingListToArchive.setStatus(ACTIVE);
        shoppingListToArchive.setUser(user);
        when(shoppingListRepository.findById(shoppingListId)).thenReturn(Optional.of(shoppingListToArchive));

        shoppingListService.executeShoppingList(shoppingListId);

        assertThat(shoppingListToArchive.getStatus()).isEqualTo(ShoppingListStatus.EXECUTED);
        verify(shoppingListRepository).findById(shoppingListId);
        verify(shoppingListRepository).save(shoppingListToArchive);
    }
}

