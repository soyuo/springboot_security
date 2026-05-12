package com.soyuo.security.controller;

import com.soyuo.security.service.SecureMessageService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final SecureMessageService secureMessageService;

    public HomeController(SecureMessageService secureMessageService) {
        this.secureMessageService = secureMessageService;
    }

    @GetMapping("/")
    public String home(Authentication authentication, Model model) {
        if (authentication != null) {
            model.addAttribute("username", authentication.getName());
            model.addAttribute("authorities", authentication.getAuthorities());
        }
        return "index";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/user")
    public String userPage(Model model) {
        model.addAttribute("message", secureMessageService.getUserMessage());
        return "user";
    }

    @GetMapping("/admin")
    public String adminPage(Model model) {
        model.addAttribute("message", secureMessageService.getAdminMessage());
        return "admin";
    }

    @GetMapping("/denied")
    public String denied() {
        return "denied";
    }
}
