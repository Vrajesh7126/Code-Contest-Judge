package com.example.contestjudgeproject.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Problem {
    @Id
    @GeneratedValue
    private Long id;
    private String title;
    private String description;
    @ManyToOne
    @JsonBackReference
    private Contest contest;
    @ElementCollection
    private List<String> inputTestCases;
    @ElementCollection
    private List<String> outputTestCases;

    private String expectedOutput;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Contest getContest() {
        return contest;
    }

    public void setContest(Contest contest) {
        this.contest = contest;
    }

    public List<String> getInputTestCases() {
        return inputTestCases;
    }

    public void setInputTestCases(List<String> inputTestCases) {
        this.inputTestCases = inputTestCases;
    }

    public List<String> getOutputTestCases() {
        return outputTestCases;
    }

    public void setOutputTestCases(List<String> outputTestCases) {
        this.outputTestCases = outputTestCases;
    }

    public String getExpectedOutput() {
        return expectedOutput;
    }

    public void setExpectedOutput(String expectedOutput) {
        this.expectedOutput = expectedOutput;
    }
}
