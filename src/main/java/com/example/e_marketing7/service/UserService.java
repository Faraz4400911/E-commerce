package com.example.e_marketing7.service;
import com.example.e_marketing7.entity.User;
import com.example.e_marketing7.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;


@Service
public class UserService {


    @Autowired
    public UserRepository repository;

    public void save_user(User u){
        repository.save(u);
    }


    public User login(String email, String password){
        Optional<User> u=repository.findByEmail(email);

        if(u!=null){
            if(u.get().getPassword().equals(password)){
                return u.get();
            }
        }

        return null;
    }



}

