package com.example.icesi.repositories;

import com.example.icesi.model.User;

import java.util.ArrayList;
import java.util.List;

public class UserRepository {

    private List<User> users = new ArrayList<>();
    private long currentId;

    public void save(User user){
        currentId++;
        user.setId(currentId);
        users.add(user);
    }

    public User findById(long id){
        return users.stream().filter(user -> user.getId()==id).findFirst().get();
    }

    public List<User> findAll(){
        return users;
    }

}
