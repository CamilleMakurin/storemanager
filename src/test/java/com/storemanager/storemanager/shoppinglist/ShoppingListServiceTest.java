package com.storemanager.storemanager.shoppinglist;

import com.storemanager.storemanager.product.model.Product;
import com.storemanager.storemanager.shoppinglist.model.ShoppingList;
import com.storemanager.storemanager.shoppinglist.model.ShoppingListStatus;
import com.storemanager.storemanager.tag.ProductTagService;
import com.storemanager.storemanager.tag.model.ProductTag;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static com.storemanager.storemanager.shoppinglist.model.ShoppingListStatus.ACTIVE;
import static java.util.List.of;
import static java.util.UUID.randomUUID;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;
import static utils.ProductUtils.createMockProduct;
import static utils.ProductUtils.createMockProductTag;

@ExtendWith(MockitoExtension.class)
class ShoppingListServiceTest {

    @Mock
    private ProductTagService productTagService;

    @Mock
    private ShoppingListRepository shoppingListRepository;

    @InjectMocks
    private ShoppingListService shoppingListService;

    @Test
    void prepareShoppingList_success() {
        // Given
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
        product3.setPricePerKg("12");
        product4.setPricePerKg("11");
        product5.setPricePerKg("10");
        product6.setPricePerKg("10");
        productTag1.setProducts(of(product1, product2));
        productTag2.setProducts(of(product3, product4));
        productTag3.setProducts(of(product5, product6));
        List<ProductTag> tags = of(productTag1, productTag2, productTag3);
        when(productTagService.getTagsByTagName(anyList())).thenReturn(tags);
        when(shoppingListRepository.save(any(ShoppingList.class))).thenReturn(new ShoppingList());

        // When
        ShoppingList result = shoppingListService.prepareShoppingList(productTagsString);

        // Then
        assertThat(result).isNotNull();
        assertThat(result.getStatus()).isEqualTo(ACTIVE);
        assertThat(result.getProducts()).hasSize(3);
        assertThat(result.getProducts().get(0)).isEqualTo(productTag1.getProducts().get(0));
        assertThat(result.getProducts().get(1)).isEqualTo(productTag2.getProducts().get(1));
        assertThat(result.getProducts().get(2)).isEqualTo(productTag3.getProducts().get(0));
        verify(productTagService, times(1)).getTagsByTagName(anyList());
        verify(shoppingListRepository, times(2)).save(any(ShoppingList.class)); // Once for archiving, once for saving the new list
    }

    @Test
    void getActiveShoppingList_success() {
        // Given
        ShoppingList expectedShoppingList = new ShoppingList();
        when(shoppingListRepository.findByStatus(ACTIVE)).thenReturn(expectedShoppingList);

        // When
        ShoppingList result = shoppingListService.getActiveShoppingList();

        // Then
        assertThat(result).isEqualTo(expectedShoppingList);
        verify(shoppingListRepository, times(1)).findByStatus(ACTIVE);
    }

    @Test
    void archiveShoppingList_success() {
        // Given
        String shoppingListId = randomUUID().toString();
        ShoppingList shoppingListToArchive = new ShoppingList();
        shoppingListToArchive.setStatus(ACTIVE);
        when(shoppingListRepository.findById(shoppingListId)).thenReturn(Optional.of(shoppingListToArchive));

        // When
        shoppingListService.archiveShoppingList(shoppingListId);

        // Then
        assertThat(shoppingListToArchive.getStatus()).isEqualTo(ShoppingListStatus.EXECUTED);
        verify(shoppingListRepository, times(1)).findById(shoppingListId);
        verify(shoppingListRepository, times(1)).save(shoppingListToArchive);
    }

    // Add more tests as needed to cover different scenarios, such as error handling
}

