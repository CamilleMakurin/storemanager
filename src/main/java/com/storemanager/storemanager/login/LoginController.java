package com.storemanager.storemanager.login;

import com.storemanager.storemanager.user.User;
import com.storemanager.storemanager.user.token.UserTokenService;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LoginController {

    private final UserTokenService tokenService;

    public LoginController(UserTokenService tokenService) {
        this.tokenService = tokenService;
    }

    @PostMapping(value = "/login", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<String> login(@RequestBody User user
    ) {
        try {
            return ResponseEntity
                    .ok()
                    .body(tokenService.generateToken(user));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(e.getMessage());
        }
    }
}
