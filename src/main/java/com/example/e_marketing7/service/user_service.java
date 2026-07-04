package com.example.e_marketing7.service;
import com.example.e_marketing7.controller.user_controller;
import com.example.e_marketing7.model.user;
import com.example.e_marketing7.repository.user_repository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;


@Service
public class user_service {


    @Autowired
    public user_repository repository;

    public void save_user(user u){
        repository.save(u);
    }


    public user  login(String email,String password){
        Optional<user> u=repository.findByEmail(email);

        if(u!=null){
            if(u.get().getPassword().equals(password)){
                return u.get();
            }
        }

        return null;
    }



}

