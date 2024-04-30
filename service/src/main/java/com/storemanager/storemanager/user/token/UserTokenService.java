package com.storemanager.storemanager.user.token;

import com.storemanager.storemanager.exception.StoreManagerException;
import com.storemanager.storemanager.user.User;
import com.storemanager.storemanager.user.UserService;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

@Component
public class UserTokenService {

    private final Map<String, User> tokens;
    private final UserService userService;

    public UserTokenService(UserService userService) {
        this.userService = userService;
        this.tokens = new HashMap<>();
    }

    public String generateToken(User user) {
        if (!userService.credentialsMatch(user)) {
            throw new StoreManagerException("Wrong username or password");
        }
        String token = UUID.randomUUID().toString();
        tokens.put(token, user);
        return token;
    }

    public boolean isValid(String token) {
        return Objects.nonNull(token) && tokens.containsKey(token);
    }

    public User resolveUser(String token) {
        User user = tokens.get(token);
        if (Objects.isNull(user)) {
            throw new StoreManagerException("Failed to resolve user by token: " + token);
        }
        return user;
    }
}
