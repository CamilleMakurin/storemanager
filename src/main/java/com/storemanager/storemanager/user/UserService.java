package com.storemanager.storemanager.user;

import com.storemanager.storemanager.exception.StoreManagerException;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User createUser(User user) {
        if (!isValidUser(user)) {
            throw new StoreManagerException("Invalid user. Username or password missing");
        }
        user.setId(UUID.randomUUID().toString());
        userRepository.save(user);
        return user;
    }

    private boolean isValidUser(User user) {
        return user != null
                && StringUtils.isNotEmpty(user.getName())
                && StringUtils.isNotEmpty(user.getPassword());
    }

    public boolean credentialsMatch(User user) {
        User existingUser = userRepository.findByName(user.getName());
        return existingUser != null && existingUser.getPassword().equals(user.getPassword());
    }
}
