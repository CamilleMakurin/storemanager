package com.storemanager.storemanager.user.model;

import com.storemanager.storemanager.product.model.Product;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@NoArgsConstructor
@Data
@Entity
@Table(name = "user_group")
public class UserGroup {

    @Id
    private String id;
    @OneToOne(targetEntity = User.class)
    @JoinColumn(name = "group_owner_id", referencedColumnName = "id")
    private User groupOwner;
    @ManyToMany(targetEntity = User.class, fetch = FetchType.EAGER)
    @JoinTable(
            name = "user_group_group_members",
            joinColumns = @JoinColumn(name = "group_members_id"),
            inverseJoinColumns = @JoinColumn(name = "user_group_id")
    )
    private List<User> groupMembers;

    public void addMember(User user) {
        if (Objects.isNull(groupMembers)) {
            groupMembers = new ArrayList<>();
        }
        if (!groupMembers.contains(user)) {
            groupMembers.add(user);
        }
    }
}
