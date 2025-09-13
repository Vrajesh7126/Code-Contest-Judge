package com.example.contestjudgeproject.service;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.contestjudgeproject.model.Submission;
import com.example.contestjudgeproject.repository.SubmissionRepository;

@Service
public class SubmissionService {

    @Autowired
    private SubmissionRepository submissionRepository;

    @Autowired
    private SubmissionQueueService submissionQueueService;

    public Submission createSubmission(Submission submission) {
        submission.setStatus("Pending");
        submission.setSubmittedAt(LocalDateTime.now());
        Submission saved = submissionRepository.save(submission);

        submissionQueueService.addSubmission(saved);
        return saved;
    }

    public Submission getSubmission(Long submissionId) {
        return submissionRepository.findById(submissionId)
                .orElseThrow(() -> new RuntimeException("Submission not found"));
    }

    public void processSubmission(Submission submission) {
        try {
            submission.setStatus("Running");
            submissionRepository.save(submission);

            Thread.sleep(2000); // simulate judge

            String code = submission.getCode();
            if (code != null && code.contains("Hello")) {
                submission.setStatus("Accepted");
            } else {
                submission.setStatus("Wrong Answer");
            }

            submissionRepository.save(submission);
        } catch (Exception e) {
            submission.setStatus("Error");
            submissionRepository.save(submission);
        }
    }

    public void updateSubmissionStatus(Long submissionId, String status) {
        Submission submission = submissionRepository.findById(submissionId)
                .orElseThrow(() -> new RuntimeException("Submission not found"));
        submission.setStatus(status);
        submissionRepository.save(submission);
    }

}
