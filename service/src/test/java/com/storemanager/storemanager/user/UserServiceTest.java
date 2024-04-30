package com.storemanager.storemanager.user;

import com.storemanager.storemanager.exception.StoreManagerException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThatExceptionOfType;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    @Test
    void createUser_success() {
        User user = getUser("userName", "123");
        User createdUser = userService.createUser(user);
        verify(userRepository).save(user);
        assertNotNull(createdUser.getId());
    }

    @Test
    void createUser_noPassword() {
        assertThatExceptionOfType(StoreManagerException.class)
                .isThrownBy(() -> userService.createUser(getUser("userName", null)))
                .withMessage("Invalid user. Username or password missing");
    }

    @Test
    void createUser_noName() {
        assertThatExceptionOfType(StoreManagerException.class)
                .isThrownBy(() -> userService.createUser(getUser(null, "123")))
                .withMessage("Invalid user. Username or password missing");
    }

    @Test
    void createUser_userNull() {
        assertThatExceptionOfType(StoreManagerException.class)
                .isThrownBy(() -> userService.createUser(null))
                .withMessage("Invalid user. Username or password missing");
    }

    @Test
    void credentialsMatch_match() {
        User user = getUser("userName", "123");
        User existingUser = getUser("userName", "123");

        when(userRepository.findByName("userName")).thenReturn(existingUser);
        assertTrue(userService.credentialsMatch(user));
    }

    @Test
    void credentialsMatch_dontMatch() {
        User user = getUser("userName", "321");
        User existingUser = getUser("userName", "123");

        when(userRepository.findByName("userName")).thenReturn(existingUser);
        assertFalse(userService.credentialsMatch(user));
    }

    @Test
    void credentialsMatch_noUser() {
        User user = getUser("userName", "321");

        when(userRepository.findByName("userName")).thenReturn(null);
        assertFalse(userService.credentialsMatch(user));
    }

    private User getUser(String userName, String password) {
        return new User(UUID.randomUUID().toString(), userName, password);
    }
}