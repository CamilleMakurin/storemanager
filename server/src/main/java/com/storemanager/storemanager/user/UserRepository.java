package com.storemanager.storemanager.user;

import com.storemanager.storemanager.user.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User, String> {

    User findByName(String name);

    List<User> findByNameStartingWith(String query);
}
