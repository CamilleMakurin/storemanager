package com.storemanager.storemanager.user;

import com.storemanager.storemanager.user.model.User;
import com.storemanager.storemanager.user.model.UserGroup;
import com.storemanager.storemanager.user.token.UserTokenService;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.stream.Collectors;

@Component
public class UserGroupService {

    private final UserGroupRepository userGroupRepository;
    private final UserTokenService tokenService;


    public UserGroupService(UserGroupRepository userGroupRepository, UserTokenService tokenService) {
        this.userGroupRepository = userGroupRepository;
        this.tokenService = tokenService;
    }

    public String createUserGroup(User user, String token) {
        User currentUser = tokenService.resolveUser(token);
        UserGroup userGroup = userGroupRepository.findByGroupMembersContains(currentUser.getId());
        if (Objects.isNull(userGroup)) {
            userGroup = new UserGroup();
            userGroup.setId(UUID.randomUUID().toString());
            userGroup.setGroupOwner(currentUser);
            userGroup.addMember(currentUser);
        }
        userGroup.addMember(user);
        userGroupRepository.save(userGroup);
        return userGroup.getId();
    }

    public List<String> getGroupMemberIds(User user) {
        UserGroup userGroup = userGroupRepository.findByGroupMembersContains(user.getId());
        return Objects.isNull(userGroup) ? List.of(user.getId()) :
                userGroup.getGroupMembers()
                        .stream()
                        .map(User::getId)
                        .collect(Collectors.toList());
    }
}
