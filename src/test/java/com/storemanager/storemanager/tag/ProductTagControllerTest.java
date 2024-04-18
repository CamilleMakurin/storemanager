package com.storemanager.storemanager.tag;

import static java.util.List.of;
import static java.util.UUID.randomUUID;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.when;
import static org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR;
import static com.storemanager.storemanager.util_test.ProductUtils.createMockProductTag;
import static com.storemanager.storemanager.util_test.ProductUtils.createMockProductTagDto;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;

import com.storemanager.storemanager.tag.model.ProductTag;
import com.storemanager.storemanager.tag.model.ProductTagDto;

@ExtendWith(MockitoExtension.class)
class ProductTagControllerTest {

    @Mock
    private ProductTagService productTagService;

    @InjectMocks
    private ProductTagController productTagController;

    @Test
    void getProductTags_success() {
        ProductTag productTag1 = createMockProductTag();
        ProductTag productTag2 = createMockProductTag();
        ProductTag productTag3 = createMockProductTag();
        List<ProductTag> expectedTags = of(productTag1, productTag2, productTag3);
        when(productTagService.getTags()).thenReturn(expectedTags);

        ResponseEntity<String> response = productTagController.getProductTags();

        assertThat(response.getStatusCode()).isEqualTo(HttpStatusCode.valueOf(200));
        assertThat(response.getBody()).isEqualTo(String.format("%s,%s,%s", productTag1.getTagName(), productTag2.getTagName(),
                productTag3.getTagName()));
        HttpHeaders headers = response.getHeaders();
        assertThat(headers.get("Access-Control-Allow-Origin")).contains("*");
    }

    @Test
    void getProductTags_exception() {
        doThrow(new RuntimeException("Service error")).when(productTagService).getTags();

        ResponseEntity<String> response = productTagController.getProductTags();

        assertThat(response.getStatusCode()).isEqualTo(INTERNAL_SERVER_ERROR);
        assertThat(response.getBody()).contains("Service error");
    }

    @Test
    void createProductTag_success() {
        ProductTagDto productTagDto = createMockProductTagDto();

        ResponseEntity<String> response = productTagController.createProductTag(productTagDto);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatusCode.valueOf(200));
        assertThat(response.getBody()).isEqualTo("TAG CREATED");
        HttpHeaders headers = response.getHeaders();
        assertThat(headers.get("Access-Control-Allow-Origin")).contains("*");
    }

    @Test
    void createProductTag_exception() {
        ProductTagDto productTagDto = createMockProductTagDto();
        doThrow(new RuntimeException("Service error")).when(productTagService).createProductTag(productTagDto);

        ResponseEntity<String> response = productTagController.createProductTag(productTagDto);

        assertThat(response.getStatusCode()).isEqualTo(INTERNAL_SERVER_ERROR);
        assertThat(response.getBody()).contains("Failed to create tag: Service error");
    }

    @Test
    void deleteProductTag_success() {
        String tagId = randomUUID().toString();

        ResponseEntity<String> response = productTagController.deleteProductTag(tagId);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatusCode.valueOf(200));
        assertThat(response.getBody()).isEqualTo("TAG DELETED");
        HttpHeaders headers = response.getHeaders();
        assertThat(headers.get("Access-Control-Allow-Origin")).contains("*");
    }

    @Test
    void deleteProductTag_exception() {
        String tagId = randomUUID().toString();
        doThrow(new RuntimeException("Service error")).when(productTagService).removeTag(tagId);

        ResponseEntity<String> response = productTagController.deleteProductTag(tagId);

        assertThat(response.getStatusCode()).isEqualTo(INTERNAL_SERVER_ERROR);
        assertThat(response.getBody()).contains("Failed to delete tag: Service error");
    }
}
