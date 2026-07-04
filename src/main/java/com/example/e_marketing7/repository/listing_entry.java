package com.example.e_marketing7.repository;
import com.example.e_marketing7.model.Lists;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface listing_entry extends MongoRepository<Lists,String>{

    List<Lists> id(String id);
}
