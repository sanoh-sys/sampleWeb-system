package com.example.demo.sample_api.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.stereotype.Controller;

@Controller
   public class MenuController{

    @GetMapping("/menu")
    public String view(){
        return "menu";
        }
   }