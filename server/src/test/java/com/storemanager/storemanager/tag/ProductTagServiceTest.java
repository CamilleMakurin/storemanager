package com.storemanager.storemanager.tag;

import static java.util.List.of;
import static java.util.UUID.randomUUID;
import static org.apache.commons.lang3.RandomStringUtils.randomAlphanumeric;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static com.storemanager.storemanager.util_test.ProductUtils.createMockProduct;
import static com.storemanager.storemanager.util_test.ProductUtils.createMockProductTag;
import static com.storemanager.storemanager.util_test.ProductUtils.createMockProductTagDto;

import java.util.List;

import com.storemanager.storemanager.user.UserGroupService;
import com.storemanager.storemanager.user.model.User;
import com.storemanager.storemanager.user.token.UserTokenService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.storemanager.storemanager.product.ProductRepository;
import com.storemanager.storemanager.product.model.Product;
import com.storemanager.storemanager.tag.model.ProductTag;
import com.storemanager.storemanager.tag.model.ProductTagDto;

@ExtendWith(MockitoExtension.class)
class ProductTagServiceTest {

    @Mock
    private ProductTagRepository productTagRepository;

    @Mock
    private ProductRepository productRepository;

    @Mock
    private UserTokenService tokenService;

    @Mock
    private UserGroupService userGroupService;

    @InjectMocks
    private ProductTagService productTagService;

    private User user;
    private String token = "userToken";
    private String userId = "userId";

    @BeforeEach
    void setUp() {
        user = new User();
        user.setId(userId);
    }

    @Test
    void getTags_retrievesTags() {
        List<ProductTag> expectedTags = of(createMockProductTag(), createMockProductTag());
        when(productTagRepository.findByUserIdIn(List.of(userId))).thenReturn(expectedTags);
        when(tokenService.resolveUser(any())).thenReturn(user);
        when(userGroupService.getGroupMemberIds(user)).thenReturn(List.of(user.getId()));
        List<ProductTag> result = productTagService.getTags(token);

        assertThat(result).isEqualTo(expectedTags);
        verify(productTagRepository).findByUserIdIn(List.of(userId));
    }

    @Test
    void createProductTag_createsNewTag() {
        ProductTagDto productTagDto = createMockProductTagDto();
        List<Product> productList = of(createMockProduct(), createMockProduct());
        productTagDto.setProducts(productList);
        when(productTagRepository.findByTagNameAndUserIdIn(anyString(), anyList())).thenReturn(null);
        when(tokenService.resolveUser(any())).thenReturn(user);
        when(userGroupService.getGroupMemberIds(user)).thenReturn(List.of(user.getId()));
        productTagService.createProductTag(productTagDto, token);

        verify(productTagRepository).save(any(ProductTag.class));
    }

    @Test
    void createProductTag_updatesExistingTag() {
        ProductTagDto productTagDto = createMockProductTagDto();
        List<Product> productList = of(createMockProduct(), createMockProduct());
        productTagDto.setProducts(productList);

        ProductTag existingTag = createMockProductTag(1);
        when(productTagRepository.findByTagNameAndUserIdIn(anyString(), anyList())).thenReturn(existingTag);
        when(tokenService.resolveUser(any())).thenReturn(user);
        when(userGroupService.getGroupMemberIds(user)).thenReturn(List.of(user.getId()));
        productTagService.createProductTag(productTagDto, token);

        verify(productTagRepository).save(any(ProductTag.class));
    }

    @Test
    void removeTag_removesTag() {
        String tagId = randomUUID().toString();
        doNothing().when(productTagRepository).deleteById(tagId);
        productTagService.removeTag(tagId);
        verify(productTagRepository).deleteById(tagId);
    }

    @Test
    void getTagsByTagName_getTagsByName() {
        List<String> tagNames = of(randomAlphanumeric(5, 10), randomAlphanumeric(5, 10));
        List<ProductTag> expectedTags = of(createMockProductTag(), createMockProductTag());
        when(productTagRepository.findByTagNameIn(anyList())).thenReturn(expectedTags);

        List<ProductTag> result = productTagService.getTagsByTagName(tagNames);

        assertThat(result).isEqualTo(expectedTags);
        verify(productTagRepository).findByTagNameIn(anyList());
    }
}
