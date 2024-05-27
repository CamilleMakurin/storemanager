package com.storemanager.storemanager.login;

import java.util.Map;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.storemanager.storemanager.user.model.User;
import com.storemanager.storemanager.user.token.UserTokenService;

@RestController
public class LoginController {

    private final UserTokenService tokenService;
    private final ObjectMapper objectMapper;

    public LoginController(UserTokenService tokenService) {
        this.tokenService = tokenService;
        this.objectMapper = new ObjectMapper();
    }

    @PostMapping(value = "/login", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<String> login(@RequestBody User user
    ) throws JsonProcessingException {
        try {
            String token = tokenService.generateToken(user);
            String responseBody = objectMapper.writeValueAsString(Map.of("token", token));
            return ResponseEntity.ok(responseBody);
        } catch (Exception e) {
            String errorBody = objectMapper.writeValueAsString(Map.of("error", e.getMessage()));
            return ResponseEntity.internalServerError().body(errorBody);
        }
    }
}
