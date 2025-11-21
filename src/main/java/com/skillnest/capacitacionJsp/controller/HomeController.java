package com.skillnest.capacitacionJsp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/login")
    public String login() {
        return "login";   // /WEB-INF/views/login.jsp
    }

    @GetMapping({"/", "/home"})
    public String home() {
        return "home";    // /WEB-INF/views/home.jsp
    }
}