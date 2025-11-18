package org.example.notesapiproject.Controller;


import org.example.notesapiproject.Model.Note;
import org.example.notesapiproject.Service.NoteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notes")
public class NoteController {

    private NoteService noteService;

    public NoteController(NoteService noteService){
        this.noteService = noteService;
    }



    @PostMapping
    public ResponseEntity<Note> saveNote(@RequestBody Note note){
        Note savedNote = noteService.saveNote(note);
        return ResponseEntity.ok(savedNote);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Note> getNoteById(@PathVariable long id){
        return noteService.getNoteById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public ResponseEntity<List<Note>> getAllNotes(){
        List<Note> notes = noteService.getAllNotes();
        return ResponseEntity.ok(notes);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Note> deleteNoteById(@PathVariable long id){
        noteService.deleteNoteById(id);
        return ResponseEntity.noContent().build();
    }


    @GetMapping("/pinned")
    public ResponseEntity<List<Note>> getPinnedNotes(@RequestParam(required = false) Boolean pinned){
      if(pinned == null){
          return ResponseEntity.noContent().build();
      }
        return ResponseEntity.ok(noteService.getPinnedNotes(pinned));
    }

    @GetMapping("/search")
    public List<Note> searchNotes(@RequestParam String query){
        return noteService.searchNotes(query,query);
    }


}
