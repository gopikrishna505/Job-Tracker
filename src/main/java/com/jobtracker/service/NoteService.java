package com.jobtracker.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.jobtracker.dto.NoteRequest;
import com.jobtracker.dto.NoteResponse;
import com.jobtracker.entity.Application;
import com.jobtracker.entity.Note;
import com.jobtracker.entity.User;
import com.jobtracker.repository.ApplicationRepository;
import com.jobtracker.repository.NoteRepository;
import com.jobtracker.repository.UserRepository;

@Service
public class NoteService {

    private final NoteRepository noteRepository;
    private final ApplicationRepository applicationRepository;
    private final UserRepository userRepository;

    public NoteService(
            NoteRepository noteRepository,
            ApplicationRepository applicationRepository,
            UserRepository userRepository) {

        this.noteRepository = noteRepository;
        this.applicationRepository = applicationRepository;
        this.userRepository = userRepository;
    }

    private Application getOwnedApplication(Long applicationId, String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "User not found"));

        return applicationRepository
                .findByIdAndUserId(applicationId, user.getId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Application not found"));
    }

    @Transactional(readOnly = true)
    public List<NoteResponse> getNotes(Long applicationId, String email) {
        Application application = getOwnedApplication(applicationId, email);

        return noteRepository
                .findByApplicationIdOrderByCreatedAtDescIdDesc(application.getId())
                .stream()
                .map(NoteResponse::new)
                .toList();
    }

    @Transactional
    public NoteResponse addNote(
            Long applicationId, NoteRequest request, String email) {

        Application application = getOwnedApplication(applicationId, email);

        Note note = new Note();
        note.setContent(request.getContent().trim());
        note.setApplication(application);

        return new NoteResponse(noteRepository.save(note));
    }

    @Transactional
    public void deleteNote(Long applicationId, Long noteId, String email) {
        Application application = getOwnedApplication(applicationId, email);

        Note note = noteRepository
                .findByIdAndApplicationId(noteId, application.getId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Note not found"));

        noteRepository.delete(note);
    }
}