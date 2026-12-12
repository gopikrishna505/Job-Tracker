package com.jobtracker.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.jobtracker.dto.NoteRequest;
import com.jobtracker.dto.NoteResponse;
import com.jobtracker.service.NoteService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/applications/{applicationId}/notes")
public class NoteController {

    private final NoteService noteService;

    public NoteController(NoteService noteService) {
        this.noteService = noteService;
    }

    @GetMapping
    public List<NoteResponse> getNotes(
            @PathVariable Long applicationId,
            Authentication authentication) {

        return noteService.getNotes(applicationId, authentication.getName());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public NoteResponse addNote(
            @PathVariable Long applicationId,
            @Valid @RequestBody NoteRequest request,
            Authentication authentication) {

        return noteService.addNote(
                applicationId, request, authentication.getName());
    }

    @DeleteMapping("/{noteId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteNote(
            @PathVariable Long applicationId,
            @PathVariable Long noteId,
            Authentication authentication) {

        noteService.deleteNote(
                applicationId, noteId, authentication.getName());
    }
}