package com.example.contestjudgeproject.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.contestjudgeproject.model.Problem;

public interface ProblemRepository extends JpaRepository<Problem, Long> {
}
