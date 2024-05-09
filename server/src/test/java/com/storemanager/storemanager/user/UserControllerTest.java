package com.storemanager.storemanager.user;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.storemanager.storemanager.exception.StoreManagerException;
import com.storemanager.storemanager.tag.ProductTagController;
import com.storemanager.storemanager.tag.ProductTagService;
import com.storemanager.storemanager.tag.model.ProductTag;
import com.storemanager.storemanager.user.token.UserTokenService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;

import java.util.List;

import static com.storemanager.storemanager.util_test.ProductUtils.createMockProductTag;
import static java.util.List.of;
import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.when;
import static org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR;

@ExtendWith(MockitoExtension.class)
class UserControllerTest {

    @Mock
    private UserService userService;

    @Mock
    private UserTokenService tokenService;

    @InjectMocks
    private UserController userController;


    @Test
    void createUser_success() throws JsonProcessingException {
        User user = new User();
        when(userService.createUser(user)).thenReturn(user);
        when(tokenService.generateToken(user)).thenReturn("1234567890");

        ResponseEntity<String> response = userController.createUser(user);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatusCode.valueOf(200));
        assertThat(response.getBody()).isEqualTo("{\"token\":\"1234567890\"}");
    }

    @Test
    void createUser_exception() throws JsonProcessingException {
        doThrow(new StoreManagerException("Service error")).when(userService).createUser(any());

        ResponseEntity<String> response = userController.createUser(null);

        assertThat(response.getStatusCode()).isEqualTo(INTERNAL_SERVER_ERROR);
        assertThat(response.getBody()).contains("Service error");
    }
}
