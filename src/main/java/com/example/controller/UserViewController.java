package com.example.controller;

import com.example.entity.UserEntity;
import com.example.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/users")
public class UserViewController {

    @Autowired
    private UserRepository repo;

    // 1️⃣ Show list of users
    @GetMapping
    public String viewUsers(Model model){
        model.addAttribute("users", repo.findAll());
        return "users"; // opens users.jsp
    }

    // 2️⃣ Show add-user form page
    @GetMapping("/new")
    public String showAddForm(Model model){
        model.addAttribute("user", new UserEntity());
        return "add-user"; // opens add-user.jsp
    }

    // 3️⃣ Handle form submission
    @PostMapping("/save")
    public String saveUser(@ModelAttribute UserEntity user){
        repo.save(user);
        return "redirect:/users"; // reload list page
    }
}
