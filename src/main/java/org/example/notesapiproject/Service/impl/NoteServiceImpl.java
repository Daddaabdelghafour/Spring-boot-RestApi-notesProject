package org.example.notesapiproject.Service.impl;

import org.example.notesapiproject.Model.Note;
import org.example.notesapiproject.Repository.NoteRepository;
import org.example.notesapiproject.Service.NoteService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class NoteServiceImpl implements NoteService {

    private NoteRepository repo;

    public NoteServiceImpl(NoteRepository repo){
        this.repo = repo;
    }

    @Override
    public Note saveNote(Note note){
        return repo.save(note);
    }


    @Override
    public Optional<Note> getNoteById(long id){
        return repo.findById(id);
    }

    @Override
    public List<Note> getAllNotes(){
        return repo.findAll();
    }

    @Override
    public void deleteNoteById(long id){
        repo.deleteById(id);
    }

    @Override
    public List<Note> getPinnedNotes(boolean pinned){
        return repo.findByPinned(pinned);
    }


    @Override
    public List<Note> searchNotes(String title, String content){
        return repo.findByTitleContainingIgnoreCaseOrContentContainingIgnoreCase(title,content);
    }





}
