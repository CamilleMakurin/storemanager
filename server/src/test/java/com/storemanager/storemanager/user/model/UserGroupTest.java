package com.storemanager.storemanager.user.model;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class UserGroupTest {

    @Test
    void addMember_noMembers() {
        User user = new User();
        UserGroup userGroup = new UserGroup();
        userGroup.addMember(user);
        assertTrue(userGroup.getGroupMembers().contains(user));
    }

    @Test
    void addMember_hasMembers() {
        User user = new User();
        UserGroup userGroup = new UserGroup();
        List<User> groupMembers = List.of(user);
        userGroup.setGroupMembers(groupMembers);

        User newUser = new User();

        userGroup.addMember(newUser);
        assertTrue(userGroup.getGroupMembers().contains(newUser));
        assertTrue(userGroup.getGroupMembers().contains(user));
    }

    @Test
    void addMember_addSameUser() {
        User user = new User();
        UserGroup userGroup = new UserGroup();

        userGroup.addMember(user);
        userGroup.addMember(user);
        assertTrue(userGroup.getGroupMembers().contains(user));
        assertEquals(1, userGroup.getGroupMembers().size());
    }
}