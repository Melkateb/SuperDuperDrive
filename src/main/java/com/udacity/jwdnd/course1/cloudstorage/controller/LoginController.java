package com.udacity.jwdnd.course1.cloudstorage.controller;

import java.util.Objects;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import jakarta.servlet.http.HttpSession;

import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequestMapping("/login")
public class LoginController {

    @GetMapping
    public String getLoginPage(HttpSession session, Model model) {
        Boolean signupSuccess = (Boolean) session.getAttribute("signupSuccess");
        if (Objects.nonNull(signupSuccess)) {
            System.out.println("User signed up");
            model.addAttribute("signupSuccess", signupSuccess);
            session.removeAttribute("signupSuccess");
        }
        return "login";
    }
}
