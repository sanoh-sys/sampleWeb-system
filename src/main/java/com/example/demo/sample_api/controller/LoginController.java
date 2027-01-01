package com.example.demo.sample_api.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import com.example.demo.form.LoginForm;
import org.springframework.web.bind.annotation.PostMapping;


@Controller
public class LoginController {

    private static final String LOGIN_ID = "user";
    private static final String PASSWORD = "pwd";

    @GetMapping("/login")
    public String view(Model model,LoginForm form){
        return "login"; //HTMLのloginページを返却する。
    }

    @PostMapping("/login")
    public String login(Model model,LoginForm form) {
        boolean isAuthenticated = LOGIN_ID.equals(form.getLoginId())
            && PASSWORD.equals(form.getPassword());

        if(isAuthenticated){
            return "redirect:/menu";
        }else{
            model.addAttribute("errorMsg", "ログインIDとパスワードの組み合わせが間違っています。");
            return "login";
        }
    }
}