package com.udacity.jwdnd.course1.cloudstorage.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.udacity.jwdnd.course1.cloudstorage.model.User;
import com.udacity.jwdnd.course1.cloudstorage.services.UserService;

import jakarta.servlet.http.HttpSession;
import lombok.AllArgsConstructor;

@Controller
@AllArgsConstructor
@RequestMapping("/signup")
public class SignupController {

    private UserService userService;

    @GetMapping
    public String getSignupPage(){
        return "signup";
    }

    @PostMapping
    public String processSignup(@ModelAttribute User user, Model model, HttpSession session){
        if(userService.isUsernameUsed(user.getUsername())){
            return onError("Username is already used", model);
        }
        try{
            int affectedRows = userService.createUser(user);
            if(affectedRows == 0){
                return onError("Error in creating the user", model);
            }
        }catch(RuntimeException error){
            return onError("Internal server error", model);
        }
        model.addAttribute("signupSuccess", true);
        session.setAttribute("signupSuccess", true);
        return "redirect:/login";
    }

    private String onError(String errorMessage, Model model){
        System.err.println(errorMessage);
        model.addAttribute("signupError", errorMessage);
        return "signup";
    }
}
