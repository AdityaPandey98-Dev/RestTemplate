package com.abcd.userservice.service;

import org.springframework.stereotype.Service;

import com.abcd.userservice.model.User;

@Service
public class UserService {

    public User getUser(Integer id){

        return new User(
                id,
                "Aditya",
                "Bangalore"
        );

    }

}