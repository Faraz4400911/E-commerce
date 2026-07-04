package com.example.e_marketing7.repository;

import com.example.e_marketing7.entity.Listing;
import java.util.List;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ListingRepository extends MongoRepository<Listing, String> {

    List<Listing> id(String id);
}
