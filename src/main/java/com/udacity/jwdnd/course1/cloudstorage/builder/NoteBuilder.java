package com.udacity.jwdnd.course1.cloudstorage.builder;

import org.springframework.stereotype.Component;

import com.udacity.jwdnd.course1.cloudstorage.dto.NoteDTO;
import com.udacity.jwdnd.course1.cloudstorage.model.Note;

@Component
public class NoteBuilder {

    public Note createNote(NoteDTO note) {
        return new Note(0, note.getNoteTitle(), note.getNoteDescription(), 0);
    }
}
