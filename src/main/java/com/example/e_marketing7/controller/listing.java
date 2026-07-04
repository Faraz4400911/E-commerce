package com.example.e_marketing7.controller;
import jakarta.servlet.http.HttpSession;
import org.springframework.ui.Model;

import com.example.e_marketing7.service.listings;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import com.example.e_marketing7.model.Lists;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/listing")
public class listing {


 @Autowired
 private listings service;

//
//    @GetMapping("abc")
//    public String get(){
//        return "ok";
//    }

@GetMapping("/view")
public String show_lists(Model model){
    List<Lists> members=service.get_all_members();
    System.out.println(members.size());
    model.addAttribute("members",members);
    return "index";

}
@GetMapping("/add")
public String new_list(HttpSession session, Model model){
    String role=(String)session.getAttribute("role");
    if ("admin".equals(role)) {
        return "new_form";
    }

    //redirectAttributes.addFlashAttribute("error", "You are not authorized to add listings.");
    model.addAttribute("error","you are not authorized to add listing");
    List<Lists> members=service.get_all_members();
    model.addAttribute("members",members);
    return "index";
}

@PostMapping("/create")
public String create(@ModelAttribute Lists listing,Model model){
service.listing_save(listing);
    List<Lists> members=service.get_all_members();
model.addAttribute("members",members);
return "index";
}

@GetMapping("/edit/{id}")
public String edit(@PathVariable String id,Model model,HttpSession session){
 String role=(String) session.getAttribute("role");
 if("admin".equals(role))
 {
     Lists listing=service.get_listing(id);
     model.addAttribute("listing", listing);
     return "edit";
 }

    model.addAttribute("error1","you are not authorized to edit listing");
    List<Lists> members=service.get_all_members();
    model.addAttribute("members",members);
    return "index";

}

@PostMapping("/update")
public String update(@ModelAttribute Lists listing){
   service.update_listing(listing);
   return "redirect:/listing/view";
}

@GetMapping("/delete/{id}")
public String delete(@PathVariable String id){
    service.delete_listing(id);
    return "redirect:/listing/view";
}



@GetMapping("/init")
@ResponseBody
public String init(){
    service.listing_init();
    return "data initiazled successfull..";
}




}
