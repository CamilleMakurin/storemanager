package com.storemanager.storemanager.user;

import com.storemanager.storemanager.exception.StoreManagerException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThatExceptionOfType;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    @Test
    void createUser_success() {
        User user = new User();
        user.setName("userName");
        user.setPassword("123");
        User createdUser = userService.createUser(user);
        verify(userRepository).save(user);
        assertNotNull(createdUser.getId());
    }

    @Test
    void createUser_noPassword() {
        User user = new User();
        user.setName("userName");
        assertThatExceptionOfType(StoreManagerException.class)
                .isThrownBy(() -> {
                    userService.createUser(user);
                })
                .withMessage("Invalid user. Username or password missing");
    }

    @Test
    void createUser_noName() {
        User user = new User();
        user.setPassword("123");
        assertThatExceptionOfType(StoreManagerException.class)
                .isThrownBy(() -> {
                    userService.createUser(user);
                })
                .withMessage("Invalid user. Username or password missing");
    }

    @Test
    void createUser_userNull() {
        assertThatExceptionOfType(StoreManagerException.class)
                .isThrownBy(() -> {
                    userService.createUser(null);
                })
                .withMessage("Invalid user. Username or password missing");
    }

    @Test
    void credentialsMatch_match() {
        User user = new User();
        user.setName("userName");
        user.setPassword("123");

        User existingUser = new User();
        existingUser.setName("userName");
        existingUser.setPassword("123");

        when(userRepository.findByName("userName")).thenReturn(existingUser);
        assertTrue(userService.credentialsMatch(user));
    }

    @Test
    void credentialsMatch_dontMatch() {
        User user = new User();
        user.setName("userName");
        user.setPassword("321");

        User existingUser = new User();
        existingUser.setName("userName");
        existingUser.setPassword("123");

        when(userRepository.findByName("userName")).thenReturn(existingUser);
        assertFalse(userService.credentialsMatch(user));
    }

    @Test
    void credentialsMatch_noUser() {
        User user = new User();
        user.setName("userName");
        user.setPassword("321");

        when(userRepository.findByName("userName")).thenReturn(null);
        assertFalse(userService.credentialsMatch(user));
    }
}