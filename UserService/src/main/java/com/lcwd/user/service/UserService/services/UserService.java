package com.lcwd.user.service.UserService.services;

import com.lcwd.user.service.UserService.entities.User;
import org.springframework.stereotype.Service;

import java.util.List;


public interface UserService {

    //user operations

    User saveUser(User user);


    //get all User
    List<User> getAllUser();

    //get single user of given userId
    User getUser(String userId);


}
