package com.storemanager.storemanager.shoppinglist;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.storemanager.storemanager.shoppinglist.model.ShoppingList;
import com.storemanager.storemanager.shoppinglist.model.ShoppingListStatus;

import java.util.List;

@Repository
public interface ShoppingListRepository extends JpaRepository<ShoppingList, String> {

    ShoppingList findByStatusAndUserIdIn(ShoppingListStatus status, List<String> userIds);

}
