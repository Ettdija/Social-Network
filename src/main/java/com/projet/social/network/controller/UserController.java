package com.projet.social.network.controller;

import com.projet.social.network.dao.UserDao;
import com.projet.social.network.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController(value = "/api/user")
public class UserController {
     @Autowired
     UserDao userDao;

     @GetMapping(value="/All")
    public List<User> getAllUsers(){
         return userDao.findAll();
     }
}
