package com.example.userService;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import com.example.model.user;

public class userService {
    HashMap<Integer, user> mapdb;
    public userService(){
        mapdb=new HashMap<>();
    }
    public user createUser(user userreq){
        mapdb.put(userreq.getId(),userreq);
        return userreq;
    }
    public user getUserById(int id){
        return mapdb.get(id);
    }
    public List<user> getAll(){
        return new ArrayList<>(mapdb.values());
    }
    public String deleteUserById(int id){
        mapdb.remove(id);
        return "The user was deleted";
    }
    public String updateUser(user userreq){
        mapdb.put(userreq.getId(),userreq);
        return "The user was updated";
    }
}
