package com.example.contestjudgeproject.service;

import java.io.File;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

import com.example.contestjudgeproject.model.Submission;
import com.example.contestjudgeproject.repository.SubmissionRepository;

@Service
public class SubmissionQueueService {

    private final BlockingQueue<Submission> submissionQueue = new LinkedBlockingQueue<>();

    @Autowired
    private SubmissionRepository submissionRepository;

    @Autowired
    private SubmissionProcessor submissionProcessor;

    @Autowired
    private CodeExecutionService codeExecutionService;

    @EventListener(ApplicationReadyEvent.class)
    public void startWorker() {
        Thread worker = new Thread(() -> {
            while (true) {
                Submission submission = null;
                try {
                    submission = submissionQueue.take(); // get submission from queue

                    // Step 1: mark as Running
                    submission.setStatus("Running");
                    System.out.println("---------------------Running---------------------");
                    submissionRepository.save(submission);

                    // Step 2: save code to file
                    File codeFile = codeExecutionService.saveSubmissionCode(submission.getId(), submission.getCode());

                    System.out.println("---------------------Running 2---------------------");

                    File submissionsDir = new File("submissions"); // your submissions folder
                    String userOutput = codeExecutionService.executeCode(
                            submissionsDir, // folder to save the file
                            submission, // Submission object (contains code & ID)
                            "6" // input for the program (stdin)
                    );

                    System.out.println("----------Output------------ : " + userOutput);

                    // Step 4: judge and update status
                    submission.getProblem().setExpectedOutput("6");// temp added
                    submissionProcessor.judgeSubmission(submission, userOutput);

                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                    break;
                } catch (Exception e) {
                    e.printStackTrace();
                    if (submission != null) {
                        submission.setStatus("Error");
                        submissionRepository.save(submission);
                    }
                }
            }
        }, "submission-queue-worker");

        worker.setDaemon(true);
        worker.start();
    }

    public void addSubmission(Submission submission) {
        submissionQueue.add(submission);
        System.out.println("Queue: added submission id=" + submission.getId());
    }
}
