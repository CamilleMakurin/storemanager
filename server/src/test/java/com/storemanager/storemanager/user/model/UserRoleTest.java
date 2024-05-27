package com.storemanager.storemanager.user.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UserRoleTest {


    @Test
    void isAdmin_false() {
        User user = new User();
        user.setRole(UserRole.USER);

        assertFalse(UserRole.isAdmin(user));
    }

    @Test
    void isAdmin_true() {
        User user = new User();
        user.setRole(UserRole.ADMIN);

        assertTrue(UserRole.isAdmin(user));
    }
}