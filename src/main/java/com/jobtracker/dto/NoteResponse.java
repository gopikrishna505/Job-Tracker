package com.jobtracker.dto;

import java.time.LocalDateTime;

import com.jobtracker.entity.Note;

public class NoteResponse {

    private final Long id;
    private final String content;
    private final LocalDateTime createdAt;

    public NoteResponse(Note note) {
        this.id = note.getId();
        this.content = note.getContent();
        this.createdAt = note.getCreatedAt();
    }

    public Long getId() {
        return id;
    }

    public String getContent() {
        return content;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}