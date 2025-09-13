package com.example.contestjudgeproject.service;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

import org.springframework.stereotype.Component;

import com.example.contestjudgeproject.model.Submission;

@Component
public class CodeExecutionService {
    public File saveSubmissionCode(Long submissionId, String code) throws IOException {
        // create a unique filename per submission
        String filename = "Main_" + submissionId + ".java";
        File submissionsDir = new File("submissions"); // your folder created
        if (!submissionsDir.exists()) {
            submissionsDir.mkdirs();
        }
        File codeFile = new File(submissionsDir, filename);

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(codeFile))) {
            writer.write(code);
        }

        return codeFile;
    }

    public String executeCode(File submissionsDir, Submission submission, String input)
            throws IOException, InterruptedException {
        System.out.println("---------------------Execute code 1---------------------");

        String dockerImage = "contest-judge:latest";

        // Generate unique class name based on submission ID
        String className = "Main_" + submission.getId();
        String fileName = className + ".java";

        // Replace class name in user code
        String javaCode = submission.getCode().replace("public class Main", "public class " + className);

        // Save the code to file
        File codeFile = new File(submissionsDir, fileName);
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(codeFile))) {
            bw.write(javaCode);
        }

        // Convert Windows path to Docker-friendly format
        String path = submissionsDir.getAbsolutePath().replace("\\", "/");

        // Docker command: compile and run in one line
        String dockerCmd = String.format("javac /code/%s && java -cp /code %s", fileName, className);

        // Construct ProcessBuilder
        ProcessBuilder pb = new ProcessBuilder(
                "docker", "run", "--rm",
                "-v", path + ":/code", // mount submissions folder
                dockerImage,
                "sh", "-c", dockerCmd);
        pb.redirectErrorStream(true);

        System.out.println("---------------------Execute code 2---------------------" + path);

        Process process = pb.start();

        // Pass input to the program
        try (BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(process.getOutputStream()))) {
            writer.write(input);
            writer.flush();
        }

        // Capture stdout and stderr
        BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
        StringBuilder output = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            output.append(line).append("\n");
        }

        // Wait for process to finish
        int exitCode = process.waitFor();
        System.out.println("---------------------Exit code---------------------" + exitCode);

        // Cleanup
        codeFile.delete();

        if (exitCode != 0) {
            throw new RuntimeException("Code execution failed in Docker:\n" + output.toString());
        }

        return output.toString().trim();
    }
}
