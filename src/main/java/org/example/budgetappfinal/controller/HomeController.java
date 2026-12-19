package org.example.budgetappfinal.controller;

import org.example.budgetappfinal.model.PocketBook;
import org.springframework.ui.Model;
import org.example.budgetappfinal.service.User.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomeController {
private final UserService userService;
    public HomeController(UserService User){
        this.userService = User;
    }

    @GetMapping("/")
    public String home() {
        return "home";
    }
    @GetMapping("/budget")
    public String pocketBook(@RequestParam String username, Model model) {
        PocketBook book = userService.User(username);
        model.addAttribute("name", username);
        model.addAttribute("user", book);
        return"budget";

    }
}





