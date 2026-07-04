package com.example.e_marketing7.controller;
import com.example.e_marketing7.model.Lists;
import com.example.e_marketing7.model.user;
import com.example.e_marketing7.repository.user_repository;
import com.example.e_marketing7.service.user_service;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;
import com.example.e_marketing7.service.listings;

import java.util.List;
import java.util.Optional;


@Controller
@RequestMapping("/user")
public class user_controller {


    @Autowired
    private user_service service;

    @Autowired
    private listings listing_service;

   @Autowired
   public user_repository repository;

    @GetMapping("/sign_up")
    public String sign_up(){
        return "sign_up";
    }

    @PostMapping("/sign_up")
    public String sign_up(user u,Model model){
        service.save_user(u);
        List<Lists> members=listing_service.get_all_members();
        model.addAttribute("members",members);
        return "index";
    }

    @GetMapping("/login")
    public String login(){
        return "login";
    }

    @PostMapping("/login")
    @ResponseBody
    public String login(@RequestParam String email,
                        @RequestParam String password,
                        HttpSession session){

       // Optional<user> u=repository.findByEmail(email);
        user u1=service.login(email,password);
        if(u1!=null){
            //login successfull
            session.setAttribute("role",u1.getRole());
            return "login successful";
        }

return "please login again";
    }

}
