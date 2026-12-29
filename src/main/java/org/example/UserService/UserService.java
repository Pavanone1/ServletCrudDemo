package org.example.UserService;


import org.example.User;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UserService {
    private Map<Integer, User> userDB;

    public UserService() {
        userDB = new HashMap<>();
    }

    public User createUser ( User userReq){
        userDB.put(userReq.getId(), userReq);
        return userReq;
    }

    public List<User> getAllUsers(){
        return (List<User>) userDB.values(); // collection of value return

    }

    public User getUserById(int id){
        return userDB.getOrDefault(id,null );
    }

}
