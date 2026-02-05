package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.InterviewFeedback;
import com.examly.springapp.service.InterviewFeedbackServiceImpl;
@RestController
@RequestMapping("/api/interview-feedbacks")
public class InterviewFeedbackController {

    @Autowired
    private InterviewFeedbackServiceImpl service;

    @PostMapping
    public ResponseEntity<InterviewFeedback> create(
            @RequestBody InterviewFeedback feedback) {
        return new ResponseEntity<>(service.create(feedback), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<InterviewFeedback>> getAll() {
        return new ResponseEntity<>(service.getAll(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<InterviewFeedback> getById(@PathVariable Long id) {
        InterviewFeedback fb = service.getById(id);
        return fb != null
                ? new ResponseEntity<>(fb, HttpStatus.OK)
                : new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PutMapping("/{id}")
    public ResponseEntity<InterviewFeedback> update(
            @RequestBody InterviewFeedback feedback,
            @PathVariable Long id) {

        InterviewFeedback updated = service.update(feedback, id);
        return updated != null
                ? new ResponseEntity<>(updated, HttpStatus.OK)
                : new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

  
    @GetMapping("/application/{applicationId}")
    public ResponseEntity<List<InterviewFeedback>> getByApplication(
            @PathVariable Long applicationId) {

        return new ResponseEntity<>(
                service.getByApplicationId(applicationId),
                HttpStatus.OK);
    }
}


