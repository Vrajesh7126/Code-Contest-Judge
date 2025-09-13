package com.example.contestjudgeproject.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.contestjudgeproject.model.Contest;

public interface ContestRepository extends JpaRepository<Contest, Long> {
}