package com.udacity.jwdnd.course1.cloudstorage.controller;

import java.net.MalformedURLException;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.udacity.jwdnd.course1.cloudstorage.builder.CredentialBuilder;
import com.udacity.jwdnd.course1.cloudstorage.dto.CredentialDTO;
import com.udacity.jwdnd.course1.cloudstorage.model.Credential;
import com.udacity.jwdnd.course1.cloudstorage.model.User;
import com.udacity.jwdnd.course1.cloudstorage.services.CredentialService;
import com.udacity.jwdnd.course1.cloudstorage.services.UserService;

import lombok.AllArgsConstructor;

import com.udacity.jwdnd.course1.cloudstorage.services.HomeService;

@Controller
@AllArgsConstructor
@RequestMapping("/home/credentials")
public class CredentialController {

    private final CredentialService credentialService;
    private final CredentialBuilder credentialBuilder;
    private final HomeService homeService;
    private final UserService userService;

    @GetMapping("/{credentialId}")
    public String getCredential(@PathVariable String credentialId, Model model) {
        int credentialIdNumeric = Integer.valueOf(credentialId);
        User user = userService.getSessionUser();
        Credential credential = credentialService.getCredential(user.getUserId(), credentialIdNumeric);
        model.addAttribute("unencryptedCred", credential);
        homeService.populateHomePage(model, "credentials");
        return "home";
    }

    @PostMapping
    public String createCredential(@ModelAttribute CredentialDTO credentialDTO, Model model) {
        Credential credential = credentialBuilder.buildCredential(credentialDTO);
        User user = userService.getSessionUser();
        int credentialId = credentialService.createCredential(credential, user.getUserId());
        if (credentialId <= 0) {
            return homeService.onErrorResult("Error in database", model, "credentials");
        }
        return homeService.onSuccessResult(model, "credentials");
    }

    @PostMapping("/{credentialId}")
    public String editCredential(@ModelAttribute Credential credential, Model model) {
        User user = userService.getSessionUser();
        if (!credentialService.updateCredential(credential, credential.getCredentialId(), user.getUserId())) {
            return homeService.onErrorResult("Error in editing the credential", model, "credentials");
        }
        return homeService.onSuccessResult(model, "credentials");
    }

    @GetMapping("/delete/{credentialId}")
    public String deleteCredential(@PathVariable String credentialId, Model model) {
        int credentialIdNumeric = Integer.parseInt(credentialId);
        User user = userService.getSessionUser();
        if (!credentialService.deleteCredential(credentialIdNumeric, user.getUserId())) {
            return homeService.onError("Error in deleting the credential" + credentialId, model);
        }
        return homeService.onSuccessResult(model, "credentials");
    }
}
