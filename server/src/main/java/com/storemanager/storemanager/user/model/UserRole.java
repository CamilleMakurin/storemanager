package com.storemanager.storemanager.user.model;

public enum UserRole {

    ADMIN,USER;

    public static boolean isAdmin(User user){
        return ADMIN == user.getRole();
    }
}
