package com.example.demo.sample_api.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import com.example.demo.form.LoginForm;
import org.springframework.web.bind.annotation.PostMapping;


@Controller
public class LoginController {

    @GetMapping("/login")
    public String view(Model model,LoginForm form){
        return "login"; //HTMLのloginページを返却する。
    }

    @PostMapping("/login")
    public void login(LoginForm form) {
        System.out.println(form.getLoginId());
    }
}