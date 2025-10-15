package com.rollerspeed.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    @GetMapping("/")
    public String index() {
        return "index";  // ahora la raíz carga index.html
    }

    @GetMapping("/mission")
    public String mission() {
        return "mission";
    }

    @GetMapping("/vision")
    public String vision() {
        return "vision";
    }

    @GetMapping("/values")
    public String values() {
        return "values";
    }

    @GetMapping("/services")
    public String services() {
        return "services";
    }

    @GetMapping("/register")
public String register() {
    return "register";
}

    @GetMapping("/home")
    public String home() {
        return "index";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

}
