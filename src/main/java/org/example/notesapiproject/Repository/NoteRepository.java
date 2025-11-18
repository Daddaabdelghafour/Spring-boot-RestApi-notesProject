package org.example.notesapiproject.Repository;

import org.example.notesapiproject.Model.Note;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NoteRepository extends JpaRepository<Note,Long> {

    // List<Note> findByPinnedTrue();

    List<Note> findByTagsContaining(String tag);

    List<Note> findByTitleContainingIgnoreCaseOrContentContainingIgnoreCase(String title,String content);

    List<Note> findByPinned(boolean pinned);

}
