package com.storemanager.storemanager.user;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.storemanager.storemanager.user.model.User;
import com.storemanager.storemanager.user.token.UserTokenService;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
public class UserController {

    private final UserService userService;
    private final UserTokenService tokenService;
    private final ObjectMapper objectMapper;
    private final UserGroupService userGroupService;

    public UserController(UserService userService, UserTokenService tokenService, UserGroupService userGroupService) {
        this.userService = userService;
        this.tokenService = tokenService;
        this.userGroupService = userGroupService;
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

    @GetMapping(value = "/user", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<UserResponse> getUsers(@RequestParam(name = "q", required = false) String query, @RequestHeader("token") String token)
            throws JsonProcessingException {
        try {
            return ResponseEntity.ok(new UserResponse(userService.getUsers(query, token)));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(new UserResponse(e.getMessage()));
        }
    }

    @PostMapping(value = "/user-group", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<String> createUserGroup(@RequestBody User user, @RequestHeader("token") String token
    ) throws JsonProcessingException {
        try {
            return ResponseEntity.ok(userGroupService.createUserGroup(user, token));
        } catch (Exception e) {
            String errorBody = objectMapper.writeValueAsString(Map.of("error", e.getMessage()));
            return ResponseEntity.internalServerError().body(errorBody);
        }
    }
}
