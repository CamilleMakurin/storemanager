package com.storemanager.storemanager.user;

import com.storemanager.storemanager.exception.StoreManagerException;
import com.storemanager.storemanager.user.model.User;
import com.storemanager.storemanager.user.model.UserRole;
import com.storemanager.storemanager.user.token.UserTokenService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Component
public class UserService {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    @Lazy
    private UserTokenService tokenService;

    public User createUser(User user) {
        if (!isValidUser(user)) {
            throw new StoreManagerException("Invalid user. Username or password missing");
        }
        user.setId(UUID.randomUUID().toString());
        userRepository.save(user);
        return user;
    }

    private boolean isValidUser(User user) {
        return user != null && StringUtils.isNotEmpty(user.getName()) && StringUtils.isNotEmpty(user.getPassword());
    }

    public Optional<User> getUserByName(String name) {
        return Optional.ofNullable(userRepository.findByName(name));
    }

    public List<User> getUsers(String query, String token) {
        return findUsers(query, token)
                .stream()
                .map(this::hidePassword)
                .collect(Collectors.toList());
    }

    private User hidePassword(User u) {
        u.setPassword("**********");
        return u;
    }

    private List<User> findUsers(String query, String token) {
        User currentUser = tokenService.resolveUser(token);
        if (StringUtils.isNotEmpty(query)) {
            return userRepository.findByNameStartingWith(query);
        }
        if (UserRole.isAdmin(currentUser)) {
            return userRepository.findAll();
        }
        throw new StoreManagerException("Unauthorized");
    }
}
