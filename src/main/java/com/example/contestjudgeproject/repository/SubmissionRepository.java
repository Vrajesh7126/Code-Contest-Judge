package com.example.contestjudgeproject.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.contestjudgeproject.model.Submission;

public interface SubmissionRepository extends JpaRepository<Submission, Long> {
}
