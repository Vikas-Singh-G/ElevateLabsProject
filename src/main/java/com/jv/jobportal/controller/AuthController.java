package com.jv.jobportal.controller;

import com.jv.jobportal.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {
    private final UserService userService;
    public AuthController(UserService userService){this.userService=userService;}
    @GetMapping("/login")
    public String login(){ return "login"; }
    @GetMapping("/register")
    public String registerForm(){ return "register"; }
    @PostMapping("/register")
    public String register(@RequestParam String name, @RequestParam String email, @RequestParam String password, @RequestParam String role, Model model){
        try {
            if("employer".equalsIgnoreCase(role)) userService.registerEmployer(name,email,password);
            else userService.registerApplicant(name,email,password);
            return "redirect:/login";
        } catch(Exception e){
            model.addAttribute("error", e.getMessage());
            return "register";
        }
    }
}
