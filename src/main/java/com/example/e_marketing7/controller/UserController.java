package com.example.e_marketing7.controller;
import com.example.e_marketing7.entity.Listing;
import com.example.e_marketing7.entity.User;
import com.example.e_marketing7.repository.UserRepository;
import com.example.e_marketing7.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;
import com.example.e_marketing7.service.ListingService;

import java.util.List;


@Controller
@RequestMapping("/user")
public class UserController {


    @Autowired
    private UserService service;

    @Autowired
    private ListingService listing_service;

   @Autowired
   public UserRepository repository;

    @GetMapping("/sign_up")
    public String sign_up(){
        return "sign_up";
    }

    @PostMapping("/sign_up")
    public String sign_up(User u, Model model){
        service.save_user(u);
        List<Listing> members=listing_service.get_all_members();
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
        User u1=service.login(email,password);
        if(u1!=null){
            //login successfull
            session.setAttribute("role",u1.getRole());
            return "login successful";
        }

return "please login again";
    }

}
