package com.example.contestjudgeproject.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.example.contestjudgeproject.model.Submission;
import com.example.contestjudgeproject.repository.SubmissionRepository;

@Component
public class SubmissionProcessor {

    @Autowired
    private SubmissionRepository submissionRepository;

    public void process(Submission submission) {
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

    public void judgeSubmission(Submission submission, String userOutput) {
        String expectedOutput = submission.getProblem().getExpectedOutput(); // make sure Problem has this field

        if (userOutput.trim().equals(expectedOutput.trim())) {
            submission.setStatus("Accepted");
        } else {
            submission.setStatus("Wrong Answer");
        }

        submissionRepository.save(submission);
    }
}
