package com.jobtracker.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jobtracker.entity.Note;

public interface NoteRepository extends JpaRepository<Note, Long> {

    List<Note> findByApplicationIdOrderByCreatedAtDescIdDesc(Long applicationId);

    Optional<Note> findByIdAndApplicationId(Long id, Long applicationId);

    void deleteByApplicationId(Long applicationId);
}