package com.example.e_marketing7.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "list")
public class Lists {

      @Id
    private String id;
    private String name;
    private String description;
    private String price;



   public Lists(){}

  public   Lists(String name,String description,String price){
        this.name=name;
        this.description=description;
        this.price=price;
    }









    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }




}
