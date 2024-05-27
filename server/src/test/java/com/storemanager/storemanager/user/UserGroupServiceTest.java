package com.storemanager.storemanager.user;

import com.storemanager.storemanager.user.model.UserGroup;
import com.storemanager.storemanager.user.token.UserTokenService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import com.storemanager.storemanager.exception.StoreManagerException;
import com.storemanager.storemanager.user.model.User;
import com.storemanager.storemanager.user.model.UserRole;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;


import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UserGroupServiceTest {

    @Mock
    private UserGroupRepository userGroupRepository;

    @Mock
    private UserTokenService tokenService;

    @InjectMocks
    private UserGroupService userGroupService;

    @BeforeEach
    void setUp() {
    }

    @Test
    void testCreateUserGroup_NewGroup() {
        User currentUser = new User();
        currentUser.setId("currentUserId");
        String token = "someToken";

        when(tokenService.resolveUser(token)).thenReturn(currentUser);
        when(userGroupRepository.findByGroupMembersContains(currentUser.getId())).thenReturn(null);

        User newUser = new User();
        newUser.setId("newUserId");
        userGroupService.createUserGroup(newUser, token);

        verify(userGroupRepository).save(any());
    }

    @Test
    void testCreateUserGroup_ExistingGroup() {
        User currentUser = new User();
        currentUser.setId("currentUserId");
        String token = "someToken";

        UserGroup existingGroup = new UserGroup();
        existingGroup.setId("groupId");
        existingGroup.setGroupOwner(currentUser);
        List <User>oldMembers = new ArrayList();
        oldMembers.add(currentUser);
        existingGroup.setGroupMembers(oldMembers);

        when(tokenService.resolveUser(token)).thenReturn(currentUser);
        when(userGroupRepository.findByGroupMembersContains(currentUser.getId())).thenReturn(existingGroup);
        when(userGroupRepository.save(existingGroup)).thenAnswer(invocation -> invocation.getArgument(0));

        User newUser = new User();
        newUser.setId("newUserId");

        userGroupService.createUserGroup(newUser, token);

        verify(userGroupRepository).save(existingGroup);
        List<User> groupMembers = existingGroup.getGroupMembers();
        assertTrue(groupMembers.contains(newUser));
        assertTrue(groupMembers.contains(currentUser));
    }

    @Test
    void testGetGroupMemberIds_NoGroup() {
        User user = new User();
        user.setId("userId");

        when(userGroupRepository.findByGroupMembersContains(user.getId())).thenReturn(null);

        List<String> memberIds = userGroupService.getGroupMemberIds(user);

        assertEquals(1, memberIds.size());
        assertEquals("userId", memberIds.get(0));
    }

    @Test
    void testGetGroupMemberIds_WithGroup() {
        User user = new User();
        user.setId("userId");

        UserGroup userGroup = new UserGroup();
        userGroup.setId("groupId");

        User member1 = new User();
        member1.setId("member1");

        User member2 = new User();
        member2.setId("member2");

        userGroup.setGroupMembers(List.of(member1, member2));

        when(userGroupRepository.findByGroupMembersContains(user.getId())).thenReturn(userGroup);

        List<String> memberIds = userGroupService.getGroupMemberIds(user);

        assertEquals(2, memberIds.size());
        assertTrue(memberIds.contains("member1"));
        assertTrue(memberIds.contains("member2"));
    }
}