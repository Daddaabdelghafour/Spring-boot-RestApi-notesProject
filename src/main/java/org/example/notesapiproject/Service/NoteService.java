package org.example.notesapiproject.Service;

import org.example.notesapiproject.Model.Note;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public interface NoteService {

    Note saveNote(Note note);
    Optional<Note> getNoteById(long id);
    List<Note> getAllNotes();
    void deleteNoteById(long id);
    List<Note> searchNotes(String title, String content);
    List<Note> getPinnedNotes(boolean pinned);
}
