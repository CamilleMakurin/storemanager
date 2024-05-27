package com.storemanager.storemanager.user.model;

import com.storemanager.storemanager.user.model.User;
import lombok.Data;

@Data
public class UserToken {

    private User user;
    private String token;
}
