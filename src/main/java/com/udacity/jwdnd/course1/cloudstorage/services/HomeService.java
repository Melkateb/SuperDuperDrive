package com.udacity.jwdnd.course1.cloudstorage.services;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.ui.Model;

import com.udacity.jwdnd.course1.cloudstorage.model.Credential;
import com.udacity.jwdnd.course1.cloudstorage.model.File;
import com.udacity.jwdnd.course1.cloudstorage.model.Note;
import com.udacity.jwdnd.course1.cloudstorage.model.User;

import lombok.AllArgsConstructor;

@AllArgsConstructor
@Service
public class HomeService {

    private final FileService fileService;
    private final UserService userService;
    private final NoteService noteService;
    private final CredentialService credentialService;

    public String onError(String errorMessage, Model model) {
        model.addAttribute("errorMsg", errorMessage);
        return "result";
    }

    public String onErrorResult(String errorMessage, Model mode, String selectedView) {
        mode.addAttribute("errorMsg", errorMessage);
        populateHomePage(mode, selectedView);
        return "home";
    }

    public String onSuccessResult(Model model, String selectedView) {
        model.addAttribute("successMessage", true);
        populateHomePage(model, selectedView);
        return "home";
    }

    public void populateHomePage(Model model, String selectedView) {
        User user = userService.getSessionUser();
        List<File> files = fileService.getFiles(user.getUserId());
        List<Note> notes = noteService.getNotes(user.getUserId());
        List<Credential> credentials = credentialService.getCredentials(user.getUserId());
        model.addAttribute("files", files);
        model.addAttribute("notes", notes);
        model.addAttribute("credentials", credentials);
        model.addAttribute("selectedView", selectedView);
    }
}
