package com.example.e_marketing7.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.e_marketing7.repository.listing_entry;
import com.example.e_marketing7.model.Lists;

import java.util.List;

@Service
public class listings {


    @Autowired
    private listing_entry listing_repository;


    public List<Lists> get_all_members(){
        return listing_repository.findAll();
    }

    public void listing_save(Lists listing){
        listing_repository.save(listing);
    }


public Lists get_listing(String id){
       var listing=  listing_repository.findById(id).orElse(null);
       return listing;
}

public void update_listing(Lists listing  ){
listing_repository.save(listing);
}



public void delete_listing(String id){
       listing_repository.deleteById(id);
}



    public void listing_init() {

        listing_repository.save(new Lists(
                "Family House",
                "A spacious 5-bedroom family house with a large backyard and garage.",
                "320000"));

        listing_repository.save(new Lists(
                "Studio Apartment",
                "A compact studio apartment ideal for students and working professionals.",
                "90000"));

        listing_repository.save(new Lists(
                "Commercial Shop",
                "A shop located in a busy market area with high customer traffic.",
                "150000"));

        listing_repository.save(new Lists(
                "Luxury Villa",
                "A luxurious villa with swimming pool, garden, and 6 bedrooms.",
                "850000"));

        listing_repository.save(new Lists(
                "Modern Apartment",
                "A modern 3-bedroom apartment with city views and parking.",
                "180000"));

        listing_repository.save(new Lists(
                "Farm House",
                "A peaceful farmhouse surrounded by greenery and open land.",
                "450000"));

        listing_repository.save(new Lists(
                "Office Space",
                "A furnished office space suitable for startups and businesses.",
                "275000"));

        listing_repository.save(new Lists(
                "Retail Store",
                "A retail shop in a prime shopping district.",
                "190000"));

        listing_repository.save(new Lists(
                "Town House",
                "A beautiful townhouse located in a secure gated community.",
                "260000"));

        listing_repository.save(new Lists(
                "Beach House",
                "A stunning beachfront house with sea views.",
                "980000"));

        listing_repository.save(new Lists(
                "Mountain Cabin",
                "A cozy wooden cabin located in the mountains.",
                "230000"));

        listing_repository.save(new Lists(
                "Penthouse",
                "A premium penthouse with rooftop terrace and luxury interiors.",
                "1200000"));

        listing_repository.save(new Lists(
                "Warehouse",
                "A spacious warehouse suitable for storage and logistics.",
                "400000"));

        listing_repository.save(new Lists(
                "Industrial Plot",
                "An industrial plot located in the manufacturing zone.",
                "700000"));

        listing_repository.save(new Lists(
                "Residential Plot",
                "A 10-marla residential plot in a developed society.",
                "210000"));

        listing_repository.save(new Lists(
                "Corner Plot",
                "A corner residential plot with park-facing location.",
                "280000"));

        listing_repository.save(new Lists(
                "Hostel Building",
                "A hostel building with 40 furnished rooms.",
                "650000"));

        listing_repository.save(new Lists(
                "Duplex House",
                "A stylish duplex house with modern architecture.",
                "430000"));

        listing_repository.save(new Lists(
                "Guest House",
                "A fully furnished guest house near the city center.",
                "350000"));

        listing_repository.save(new Lists(
                "Hotel",
                "A 20-room hotel with restaurant and conference hall.",
                "1800000"));

        listing_repository.save(new Lists(
                "Restaurant Space",
                "A commercial property suitable for restaurants and cafes.",
                "390000"));

        listing_repository.save(new Lists(
                "Coffee Shop",
                "A ready-to-operate coffee shop in a busy location.",
                "250000"));

        listing_repository.save(new Lists(
                "Luxury Condo",
                "A luxury condominium with gym and swimming pool access.",
                "540000"));

        listing_repository.save(new Lists(
                "Single Room",
                "A furnished single room available for rent.",
                "30000"));

        listing_repository.save(new Lists(
                "Double Room",
                "A spacious double room with attached bathroom.",
                "45000"));

        listing_repository.save(new Lists(
                "Office Floor",
                "A complete office floor with meeting rooms and reception.",
                "900000"));

        listing_repository.save(new Lists(
                "Shopping Mall Unit",
                "A commercial unit inside a popular shopping mall.",
                "680000"));

        listing_repository.save(new Lists(
                "Bungalow",
                "A beautiful bungalow with landscaped garden and parking.",
                "780000"));

        listing_repository.save(new Lists(
                "Residential Flat",
                "A 2-bedroom flat in a family-friendly neighborhood.",
                "140000"));

        listing_repository.save(new Lists(
                "Vacation Cottage",
                "A peaceful vacation cottage surrounded by nature.",
                "310000"));

        listing_repository.save(new Lists(
                "Lake View House",
                "A beautiful house with a stunning lake view.",
                "670000"));

        listing_repository.save(new Lists(
                "Business Plaza",
                "A commercial plaza with multiple rental units.",
                "2500000"));

        listing_repository.save(new Lists(
                "Student Hostel",
                "Affordable student hostel near universities with Wi-Fi.",
                "120000"));

        System.out.println("Data is initilaized");
    }
//
//    public Lists get() {
//    }
}
