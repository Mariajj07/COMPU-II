package com.example.icesi.services;

import com.example.icesi.model.Role;
import com.example.icesi.model.User;
import com.example.icesi.repositories.RoleRepository;
import com.example.icesi.repositories.UserRepository;

import java.util.ArrayList;
import java.util.List;

public class RoleService {

    private List<Role> roles = new ArrayList<>();
    private RoleRepository roleRepository;
    private UserRepository userRepository;

    public void setRepository(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    public void addRole(String name){
        Role role = new Role();
        role.setName(name);
        roleRepository.save(role);

    }

    public void addUserToRole(long idUser,long idRole){
        Role role = roleRepository.findById(idRole);
        User user = userRepository.findById(idUser);

        role.getUsers().add(user);
        user.getRoles().add(role);

    }

}
