package com.example.icesi.repositories;

import com.example.icesi.model.Role;

import java.util.ArrayList;
import java.util.List;

public class RoleRepository {
    private List<Role> roles = new ArrayList<>();

    public void save(Role role){
        roles.add(role);
    }

    public Role findById(long id){
        return roles.stream().filter(role -> role.getId()==id).findFirst().get();
    }
}
