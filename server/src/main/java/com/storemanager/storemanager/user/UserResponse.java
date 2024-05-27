package com.storemanager.storemanager.user;

import com.storemanager.storemanager.product.model.ProductList;
import com.storemanager.storemanager.user.model.User;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@NoArgsConstructor
@Data
public class UserResponse {

    private List<User> users;
    private String error;

    public UserResponse(List<User> users) {
        this.users = users;
    }

    public UserResponse(String error) {
        this.error = error;
    }
}
