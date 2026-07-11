package com.abcd.orderservice.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.abcd.orderservice.dto.User;

@Service
public class OrderService {

    @Autowired
    private RestTemplate restTemplate;

    public User getUser(Integer id){

        String url =
                "http://localhost:8081/users/" + id;

        return restTemplate.getForObject(
                url,
                User.class
        );

    }

}