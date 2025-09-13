package com.example.contestjudgeproject.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.contestjudgeproject.model.Contest;
import com.example.contestjudgeproject.model.Submission;
import com.example.contestjudgeproject.repository.ContestRepository;
import com.example.contestjudgeproject.repository.SubmissionRepository;

@Service
public class ContestService {

    @Autowired
    private ContestRepository contestRepository;

    @Autowired
    private SubmissionRepository submissionRepository;

    public Contest getContest(Long contestId) {
        return contestRepository.findById(contestId)
                .orElseThrow(() -> new RuntimeException("Contest not found"));
    }

    public Map<String, Integer> getLeaderboard(Long contestId) {
        List<Submission> submissions = submissionRepository.findAll();
        Map<String, Integer> leaderboard = new HashMap<>();

        for (Submission sub : submissions) {
            if (sub.getProblem().getContest().getId().equals(contestId)
                    && "Accepted".equals(sub.getStatus())) {
                String username = sub.getUser().getUsername();
                leaderboard.put(username, leaderboard.getOrDefault(username, 0) + 1);
            }
        }
        return leaderboard;
    }
}
