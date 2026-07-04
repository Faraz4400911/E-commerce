package com.example.e_marketing7.controller;

import com.example.e_marketing7.entity.Listing;
import com.example.e_marketing7.service.ListingService;
import jakarta.servlet.http.HttpSession;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/listing")
public class ListingController {

    @Autowired private ListingService service;

    //
    //    @GetMapping("abc")
    //    public String get(){
    //        return "ok";
    //    }

    @GetMapping("/view")
    public String show_lists(Model model) {
        List<Listing> members = service.get_all_members();
        System.out.println(members.size());
        model.addAttribute("members", members);
        return "index";
    }

    @GetMapping("/add")
    public String new_list(HttpSession session, Model model) {
        String role = (String) session.getAttribute("role");
        if ("admin".equals(role)) {
            return "new_form";
        }

        // redirectAttributes.addFlashAttribute("error", "You are not authorized to add listings.");
        model.addAttribute("error", "you are not authorized to add listing");
        List<Listing> members = service.get_all_members();
        model.addAttribute("members", members);
        return "index";
    }

    @PostMapping("/create")
    public String create(@ModelAttribute Listing listing, Model model) {
        service.listing_save(listing);
        List<Listing> members = service.get_all_members();
        model.addAttribute("members", members);
        return "index";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable String id, Model model, HttpSession session) {
        String role = (String) session.getAttribute("role");
        if ("admin".equals(role)) {
            Listing listing = service.get_listing(id);
            model.addAttribute("listing", listing);
            return "edit";
        }

        model.addAttribute("error1", "you are not authorized to edit listing");
        List<Listing> members = service.get_all_members();
        model.addAttribute("members", members);
        return "index";
    }

    @PostMapping("/update")
    public String update(@ModelAttribute Listing listing) {
        service.update_listing(listing);
        return "redirect:/listing/view";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable String id) {
        service.delete_listing(id);
        return "redirect:/listing/view";
    }

    @GetMapping("/init")
    @ResponseBody
    public String init() {
        service.listing_init();
        return "data initiazled successfull..";
    }
}
