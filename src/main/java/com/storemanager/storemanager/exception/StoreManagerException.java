package com.storemanager.storemanager.exception;

public class StoreManagerException extends RuntimeException {


    public StoreManagerException(String message) {
        super(message);
    }

    public StoreManagerException(String message, Throwable cause) {
        super(message, cause);
    }
}
