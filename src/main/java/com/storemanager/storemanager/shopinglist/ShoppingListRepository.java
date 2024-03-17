package com.storemanager.storemanager.shopinglist;

import com.storemanager.storemanager.shopinglist.model.ShoppingList;
import com.storemanager.storemanager.shopinglist.model.ShoppingListStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ShoppingListRepository extends JpaRepository<ShoppingList, String> {


    ShoppingList findByStatus(ShoppingListStatus status);

}
