package com.udacity.jwdnd.course1.cloudstorage.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import com.udacity.jwdnd.course1.cloudstorage.builder.NoteBuilder;
import com.udacity.jwdnd.course1.cloudstorage.dto.NoteDTO;
import com.udacity.jwdnd.course1.cloudstorage.model.Note;
import com.udacity.jwdnd.course1.cloudstorage.model.User;
import com.udacity.jwdnd.course1.cloudstorage.services.NoteService;
import com.udacity.jwdnd.course1.cloudstorage.services.UserService;
import com.udacity.jwdnd.course1.cloudstorage.services.HomeService;

import lombok.AllArgsConstructor;

import org.springframework.web.bind.annotation.PostMapping;

@Controller
@AllArgsConstructor
@RequestMapping("/home/notes")
public class NoteController {

    private final HomeService homeService;
    private final NoteBuilder noteBuilder;
    private final NoteService noteService;
    private final UserService userService;

    @PostMapping("/{noteId}")
    public String updateNote(@ModelAttribute Note note, @RequestParam String noteId, Model model) {
        User user = userService.getSessionUser();
        if (!noteService.updateNote(note, Integer.valueOf(noteId), user.getUserId())) {
            return homeService.onErrorResult("Error in editing the note", model, "notes");
        }
        return homeService.onSuccessResult(model, "notes");
    }

    @PostMapping
    public String createNote(@ModelAttribute NoteDTO inputNote, Model model) {
        if (inputNote.getNoteDescription().isEmpty() || inputNote.getNoteTitle().isEmpty()) {
            return homeService.onErrorResult("Please fill the title and the description", model, "notes");
        }
        Note note = noteBuilder.createNote(inputNote);
        User user = userService.getSessionUser();
        int noteId = noteService.createNote(note, user.getUserId());
        if (noteId <= 0) {
            return homeService.onErrorResult("Error in creating the note", model, "notes");
        }
        return homeService.onSuccessResult(model, "notes");
    }

    @GetMapping("/delete/{noteId}")
    public String deleteNote(@PathVariable String noteId, Model model) {
        User user = userService.getSessionUser();
        if (!noteService.deleteNote(Integer.parseInt(noteId), user.getUserId())) {
            return homeService.onErrorResult("Error in deleting the note", model, "notes");
        }
        return homeService.onSuccessResult(model, "notes");
    }
}
