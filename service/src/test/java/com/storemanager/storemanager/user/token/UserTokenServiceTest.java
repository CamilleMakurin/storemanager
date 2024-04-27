package com.storemanager.storemanager.user.token;

import com.storemanager.storemanager.exception.StoreManagerException;
import com.storemanager.storemanager.user.User;
import com.storemanager.storemanager.user.UserService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThatExceptionOfType;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;


@ExtendWith(MockitoExtension.class)
class UserTokenServiceTest {

    @Mock
    private UserService userService;

    @InjectMocks
    private UserTokenService userTokenService;

    @Test
    void generateToken_success() {
        User user = new User();
        when(userService.credentialsMatch(user)).thenReturn(true);
        String token = userTokenService.generateToken(user);
        assertNotNull(token);
        assertSame(user, userTokenService.resolveUser(token));
        assertTrue(userTokenService.isValid(token));
    }

    @Test
    void generateToken_wrongUser() {
        User user = new User();
        when(userService.credentialsMatch(user)).thenReturn(false);
        assertThatExceptionOfType(StoreManagerException.class)
                .isThrownBy(() -> {
                    userTokenService.generateToken(user);
                })
                .withMessage("Wrong username or password");
    }

    @Test
    void isValid_invalidToken() {
        assertFalse(userTokenService.isValid("sometoken"));
    }

    @Test
    void isValid_noToken() {
        assertFalse(userTokenService.isValid(null));
    }

    @Test
    void resolveUser_exception() {
        assertThatExceptionOfType(StoreManagerException.class)
                .isThrownBy(() -> {
                    userTokenService.resolveUser("sometoken");
                })
                .withMessage("Failed to resolve user by token: sometoken");
    }
}