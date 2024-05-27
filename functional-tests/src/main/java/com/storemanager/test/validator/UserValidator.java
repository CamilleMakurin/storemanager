package com.storemanager.test.validator;

import com.storemanager.storemanager.exception.StoreManagerException;
import com.storemanager.storemanager.product.model.Product;
import com.storemanager.storemanager.tag.model.ProductTag;
import com.storemanager.storemanager.user.model.User;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static org.junit.Assert.*;

public class UserValidator {

    public void validateUsers(List<User> users, List<Map<String, String>> expectedValues) {
        expectedValues.forEach(m -> validateUser(m,
                users.stream()
                        .filter(u -> u.getId().equals(m.get("id")))
                        .findFirst().orElseThrow(() -> new StoreManagerException("No user found for id" + m.get("id")))));
    }

    private void validateUser(Map<String, String> expectedValues, User user) {
        assertEquals(expectedValues.get("id"), user.getId());
        assertEquals(expectedValues.get("name"), user.getName());
        assertEquals(expectedValues.get("password"), user.getPassword());
        assertNotNull(user.getRole());
    }

}
