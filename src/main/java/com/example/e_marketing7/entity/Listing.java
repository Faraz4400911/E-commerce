package com.example.e_marketing7.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "list")
public class Listing {

    @Id
    private String id;
    private String name;
    private String description;
    private String price;

    public Listing(String name, String desc, String price) {
        this.name = name;
        this.description = desc;
        this.price = price;
    }

}
