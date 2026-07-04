package com.example.e_marketing7.service;

import com.example.e_marketing7.entity.Listing;
import com.example.e_marketing7.repository.ListingRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ListingService {

    @Autowired private ListingRepository listing_repository;

    public List<Listing> get_all_members() {
        return listing_repository.findAll();
    }

    public void listing_save(Listing listing) {
        listing_repository.save(listing);
    }

    public Listing get_listing(String id) {
        var listing = listing_repository.findById(id).orElse(null);
        return listing;
    }

    public void update_listing(Listing listing) {
        listing_repository.save(listing);
    }

    public void delete_listing(String id) {
        listing_repository.deleteById(id);
    }

    public void listing_init() {

        listing_repository.save(
                new Listing(
                        "Family House",
                        "A spacious 5-bedroom family house with a large backyard and garage.",
                        "320000"));

        listing_repository.save(
                new Listing(
                        "Studio Apartment",
                        "A compact studio apartment ideal for students and working professionals.",
                        "90000"));

        listing_repository.save(
                new Listing(
                        "Commercial Shop",
                        "A shop located in a busy market area with high customer traffic.",
                        "150000"));

        listing_repository.save(
                new Listing(
                        "Luxury Villa",
                        "A luxurious villa with swimming pool, garden, and 6 bedrooms.",
                        "850000"));

        listing_repository.save(
                new Listing(
                        "Modern Apartment",
                        "A modern 3-bedroom apartment with city views and parking.",
                        "180000"));

        listing_repository.save(
                new Listing(
                        "Farm House",
                        "A peaceful farmhouse surrounded by greenery and open land.",
                        "450000"));

        listing_repository.save(
                new Listing(
                        "Office Space",
                        "A furnished office space suitable for startups and businesses.",
                        "275000"));

        listing_repository.save(
                new Listing(
                        "Retail Store", "A retail shop in a prime shopping district.", "190000"));

        listing_repository.save(
                new Listing(
                        "Town House",
                        "A beautiful townhouse located in a secure gated community.",
                        "260000"));

        listing_repository.save(
                new Listing(
                        "Beach House", "A stunning beachfront house with sea views.", "980000"));

        listing_repository.save(
                new Listing(
                        "Mountain Cabin",
                        "A cozy wooden cabin located in the mountains.",
                        "230000"));

        listing_repository.save(
                new Listing(
                        "Penthouse",
                        "A premium penthouse with rooftop terrace and luxury interiors.",
                        "1200000"));

        listing_repository.save(
                new Listing(
                        "Warehouse",
                        "A spacious warehouse suitable for storage and logistics.",
                        "400000"));

        listing_repository.save(
                new Listing(
                        "Industrial Plot",
                        "An industrial plot located in the manufacturing zone.",
                        "700000"));

        listing_repository.save(
                new Listing(
                        "Residential Plot",
                        "A 10-marla residential plot in a developed society.",
                        "210000"));

        listing_repository.save(
                new Listing(
                        "Corner Plot",
                        "A corner residential plot with park-facing location.",
                        "280000"));

        listing_repository.save(
                new Listing(
                        "Hostel Building", "A hostel building with 40 furnished rooms.", "650000"));

        listing_repository.save(
                new Listing(
                        "Duplex House",
                        "A stylish duplex house with modern architecture.",
                        "430000"));

        listing_repository.save(
                new Listing(
                        "Guest House",
                        "A fully furnished guest house near the city center.",
                        "350000"));

        listing_repository.save(
                new Listing(
                        "Hotel",
                        "A 20-room hotel with restaurant and conference hall.",
                        "1800000"));

        listing_repository.save(
                new Listing(
                        "Restaurant Space",
                        "A commercial property suitable for restaurants and cafes.",
                        "390000"));

        listing_repository.save(
                new Listing(
                        "Coffee Shop",
                        "A ready-to-operate coffee shop in a busy location.",
                        "250000"));

        listing_repository.save(
                new Listing(
                        "Luxury Condo",
                        "A luxury condominium with gym and swimming pool access.",
                        "540000"));

        listing_repository.save(
                new Listing("Single Room", "A furnished single room available for rent.", "30000"));

        listing_repository.save(
                new Listing(
                        "Double Room", "A spacious double room with attached bathroom.", "45000"));

        listing_repository.save(
                new Listing(
                        "Office Floor",
                        "A complete office floor with meeting rooms and reception.",
                        "900000"));

        listing_repository.save(
                new Listing(
                        "Shopping Mall Unit",
                        "A commercial unit inside a popular shopping mall.",
                        "680000"));

        listing_repository.save(
                new Listing(
                        "Bungalow",
                        "A beautiful bungalow with landscaped garden and parking.",
                        "780000"));

        listing_repository.save(
                new Listing(
                        "Residential Flat",
                        "A 2-bedroom flat in a family-friendly neighborhood.",
                        "140000"));

        listing_repository.save(
                new Listing(
                        "Vacation Cottage",
                        "A peaceful vacation cottage surrounded by nature.",
                        "310000"));

        listing_repository.save(
                new Listing(
                        "Lake View House",
                        "A beautiful house with a stunning lake view.",
                        "670000"));

        listing_repository.save(
                new Listing(
                        "Business Plaza",
                        "A commercial plaza with multiple rental units.",
                        "2500000"));

        listing_repository.save(
                new Listing(
                        "Student Hostel",
                        "Affordable student hostel near universities with Wi-Fi.",
                        "120000"));

        System.out.println("Data is initilaized");
    }
    //
    //    public Lists get() {
    //    }
}
