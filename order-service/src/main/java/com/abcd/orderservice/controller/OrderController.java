package com.abcd.orderservice.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.abcd.orderservice.dto.User;
import com.abcd.orderservice.service.OrderService;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @GetMapping("/user/{id}")
    public User getUser(@PathVariable Integer id){

        return orderService.getUser(id);

    }

}