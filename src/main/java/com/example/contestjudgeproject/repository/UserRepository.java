package com.example.contestjudgeproject.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.contestjudgeproject.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
    // you can also add custom methods later, e.g.
    User findByUsername(String username);
}