package com.storemanager.storemanager.user;

import com.storemanager.storemanager.user.model.UserGroup;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;


public interface UserGroupRepository extends JpaRepository<UserGroup, String> {

    @Query("SELECT ug FROM UserGroup ug JOIN ug.groupMembers gm WHERE gm.id = :memberId")
    UserGroup findByGroupMembersContains(@Param("memberId") String memberId);
}


