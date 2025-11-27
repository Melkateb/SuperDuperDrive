package com.udacity.jwdnd.course1.cloudstorage.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.udacity.jwdnd.course1.cloudstorage.mapper.NoteMapper;
import com.udacity.jwdnd.course1.cloudstorage.model.Note;

import lombok.AllArgsConstructor;

@AllArgsConstructor
@Service
public class NoteService {

    private final NoteMapper noteMapper;

    public List<Note> getNotes(int userId) {
        return noteMapper.getByUserId(userId);
    }

    public int createNote(Note note, int userId) {
        Note insertedNote = new Note();
        insertedNote.setUserId(userId);
        insertedNote.setNoteTitle(note.getNoteTitle());
        insertedNote.setNoteDescription(note.getNoteDescription());
        return noteMapper.create(insertedNote);
    }

    public boolean updateNote(Note note, int noteId, int userId) {
        Note updatedNote = new Note();
        updatedNote.setNoteId(noteId);
        updatedNote.setUserId(userId);
        updatedNote.setNoteDescription(note.getNoteDescription());
        updatedNote.setNoteTitle(note.getNoteTitle());
        return this.noteMapper.update(updatedNote) > 0;
    }

    public boolean deleteNote(int noteId, int userId) {
        return this.noteMapper.delete(noteId, userId) > 0;
    }
}
