package com.example.demo.sample_api.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.stereotype.Controller;

@Controller
public class LoginController {

    @GetMapping("/login")
    public String view(){
        return "login"; //HTMLのloginページを返却する。
    }
    
}
