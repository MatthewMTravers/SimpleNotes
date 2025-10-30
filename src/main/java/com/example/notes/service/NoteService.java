package com.example.notes.service;

import com.example.notes.entity.Note;
import com.example.notes.repository.NoteRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class NoteService {
    
    private final NoteRepository noteRepository;
    
    public NoteService(NoteRepository noteRepository) {
        this.noteRepository = noteRepository;
    }
    
    // Get all notes
    public List<Note> getAllNotes() {
        return noteRepository.findAll();
    }
    
    // Get a note by ID
    public Optional<Note> getNoteById(Long id) {
        return noteRepository.findById(id);
    }
    
    // Create or update a note
    public Note saveNote(Note note) {
        return noteRepository.save(note);
    }
    
    // Delete a note by ID
    public void deleteNote(Long id) {
        noteRepository.deleteById(id);
    }
    
    // Check if a note exists
    public boolean noteExists(Long id) {
        return noteRepository.existsById(id);
    }
}
