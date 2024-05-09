package com.storemanager.storemanager.user;

import java.util.Map;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.storemanager.storemanager.user.token.UserTokenService;

@RestController
public class UserController {

    private final UserService userService;
    private final UserTokenService tokenService;
    private final ObjectMapper objectMapper;

    public UserController(UserService userService, UserTokenService tokenService) {
        this.userService = userService;
        this.tokenService = tokenService;
        this.objectMapper = new ObjectMapper();
    }

    @PostMapping(value = "/user/create", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<String> createUser(@RequestBody User user
    ) throws JsonProcessingException {
        try {
            String token = tokenService.generateToken(userService.createUser(user));
            String responseBody = objectMapper.writeValueAsString(Map.of("token", token));
            return ResponseEntity.ok(responseBody);
        } catch (Exception e) {
            String errorBody = objectMapper.writeValueAsString(Map.of("error", e.getMessage()));
            return ResponseEntity.internalServerError().body(errorBody);
        }
    }
}
