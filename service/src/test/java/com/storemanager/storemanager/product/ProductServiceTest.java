package com.storemanager.storemanager.product;

import static org.apache.commons.lang3.RandomStringUtils.randomAlphanumeric;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static com.storemanager.storemanager.util_test.ProductUtils.createMockProduct;

import java.util.Optional;
import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.storemanager.storemanager.exception.StoreManagerException;
import com.storemanager.storemanager.product.model.Product;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductService productService;

    //TODO Write tests for search()
    @Test
    public void search_throwsExceptionOnInvalidSearch() {
        Exception exception = assertThrows(StoreManagerException.class, () -> productService.search("", randomAlphanumeric(5,
                10), 5));

        assertThat(exception.getMessage()).contains("Failed to find products: Empty Search String");
    }

    @Test
    void createProduct_valid() {
        Product product = createMockProduct();
        when(productRepository.save(any(Product.class))).thenReturn(product);

        productService.createProduct(product);

        assertThat(product.getId()).isNotNull();
        verify(productRepository, times(1)).save(any(Product.class));
    }

    @Test
    void getProduct_valid() {
        Product product = createMockProduct();
        String productId = UUID.randomUUID().toString();
        when(productRepository.findById(productId)).thenReturn(Optional.of(product));

        Product result = productService.getProduct(productId);

        assertThat(result).isEqualTo(product);
        verify(productRepository, times(1)).findById(productId);
    }

    @Test
    void getProduct_notFound() {
        String productId = UUID.randomUUID().toString();
        when(productRepository.findById(productId)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> productService.getProduct(productId))
                .isInstanceOf(StoreManagerException.class)
                .hasMessageContaining("Failed to find product with ID");
    }
}

