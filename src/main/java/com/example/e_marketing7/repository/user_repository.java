package com.example.e_marketing7.repository;


import com.example.e_marketing7.model.user;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface user_repository extends MongoRepository<user,String> {
    Optional<user> findByEmail(String email);
}
