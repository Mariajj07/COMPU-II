package com.example.icesi.services;

import com.example.icesi.model.Role;
import com.example.icesi.model.User;
import com.example.icesi.repositories.RoleRepository;
import com.example.icesi.repositories.UserRepository;

import java.util.Arrays;
import java.util.List;

public class UserService {
    private UserRepository repository;
    private RoleRepository roleRepository;

    public void setRepository(UserRepository repository) {
        this.repository = repository;
    }

    public void setRoleRepository(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    public void addUser(String name, String username, String password) {
        User user = new User();
        user.setName(name);
        user.setUsername(username);
        user.setPassword(password);
        repository.save(user);
    }


    public void addRoleToUser(long idUser,long idRole){
        User user = repository.findById(idUser);
        Role role = roleRepository.findById(idRole);

        user.getRoles().add(role);
        role.getUsers().add(user);

    }

    public List<User> getUsers() {
        return repository.findAll();
    }

}
