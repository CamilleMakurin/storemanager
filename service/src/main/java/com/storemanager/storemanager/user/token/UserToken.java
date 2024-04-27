package com.storemanager.storemanager.user.token;

import com.storemanager.storemanager.user.User;
import lombok.Data;

@Data
public class UserToken {

    private User user;
    private String token;
}
