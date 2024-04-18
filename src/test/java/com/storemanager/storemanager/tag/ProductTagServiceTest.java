package com.storemanager.storemanager.tag;

import static java.util.List.of;
import static java.util.UUID.randomUUID;
import static org.apache.commons.lang3.RandomStringUtils.randomAlphanumeric;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static com.storemanager.storemanager.util_test.ProductUtils.createMockProduct;
import static com.storemanager.storemanager.util_test.ProductUtils.createMockProductTag;
import static com.storemanager.storemanager.util_test.ProductUtils.createMockProductTagDto;

import java.util.List;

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

    @InjectMocks
    private ProductTagService productTagService;

    @Test
    void getTags_retrievesTags() {
        List<ProductTag> expectedTags = of(createMockProductTag(), createMockProductTag());
        when(productTagRepository.findAll()).thenReturn(expectedTags);

        List<ProductTag> result = productTagService.getTags();

        assertThat(result).isEqualTo(expectedTags);
        verify(productTagRepository, times(1)).findAll();
    }

    @Test
    void createProductTag_createsNewTag() {
        ProductTagDto productTagDto = createMockProductTagDto();
        List<Product> productList = of(createMockProduct(), createMockProduct());
        productTagDto.setProducts(productList);
        when(productTagRepository.findByTagName(anyString())).thenReturn(null);

        productTagService.createProductTag(productTagDto);

        verify(productTagRepository, times(1)).save(any(ProductTag.class));
    }

    @Test
    void createProductTag_updatesExistingTag() {
        ProductTagDto productTagDto = createMockProductTagDto();
        List<Product> productList = of(createMockProduct(), createMockProduct());
        productTagDto.setProducts(productList);

        ProductTag existingTag = createMockProductTag(1);
        when(productTagRepository.findByTagName(anyString())).thenReturn(existingTag);

        productTagService.createProductTag(productTagDto);

        verify(productTagRepository, times(1)).save(any(ProductTag.class));
    }

    @Test
    void removeTag_removesTag() {
        String tagId = randomUUID().toString();
        doNothing().when(productTagRepository).deleteById(tagId);

        productTagService.removeTag(tagId);

        verify(productTagRepository, times(1)).deleteById(tagId);
    }

    @Test
    void getTagsByTagName_getTagsByName() {
        List<String> tagNames = of(randomAlphanumeric(5, 10), randomAlphanumeric(5, 10));
        List<ProductTag> expectedTags = of(createMockProductTag(), createMockProductTag());
        when(productTagRepository.findByTagNameIn(anyList())).thenReturn(expectedTags);

        List<ProductTag> result = productTagService.getTagsByTagName(tagNames);

        assertThat(result).isEqualTo(expectedTags);
        verify(productTagRepository, times(1)).findByTagNameIn(anyList());
    }
}
