package com.storemanager.storemanager.user.token;

import com.storemanager.storemanager.exception.StoreManagerException;
import com.storemanager.storemanager.user.model.User;
import com.storemanager.storemanager.user.UserService;
import com.storemanager.storemanager.user.model.UserRole;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.UUID;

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
        User user = getUser("userName", "123");
        User existingUser = getUser("userName", "123");
        when(userService.getUserByName("userName")).thenReturn(Optional.of(existingUser));
        String token = userTokenService.generateToken(user);
        assertNotNull(token);
        assertSame(existingUser, userTokenService.resolveUser(token));
        assertTrue(userTokenService.isValid(token));
    }

    @Test
    void generateToken_wrongUserName() {
        User user = new User();
        user.setName("userName");
        when(userService.getUserByName("userName")).thenReturn(Optional.empty());
        assertThatExceptionOfType(StoreManagerException.class)
                .isThrownBy(() -> userTokenService.generateToken(user))
                .withMessage("Wrong username or password");
    }

    @Test
    void generateToken_wrongPassword() {
        User user = getUser("userName", "123");
        User existingUser = getUser("userName", "321");
        when(userService.getUserByName("userName")).thenReturn(Optional.ofNullable(existingUser));
        assertThatExceptionOfType(StoreManagerException.class)
                .isThrownBy(() -> userTokenService.generateToken(user))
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
                .isThrownBy(() -> userTokenService.resolveUser("sometoken"))
                .withMessage("Failed to resolve user by token: sometoken");
    }

    private User getUser(String userName, String password) {
        return new User(UUID.randomUUID().toString(), userName, password, UserRole.USER);
    }
}