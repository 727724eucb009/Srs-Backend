package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.JobApplication;
import com.examly.springapp.service.JobApplicationServiceImpl;

@RestController
@RequestMapping("/api/job-applications")
public class JobApplicationController {

    @Autowired
    private JobApplicationServiceImpl jobApplicationService;

    @PostMapping
    public ResponseEntity<JobApplication> create(@RequestBody JobApplication job) {
        JobApplication res = jobApplicationService.create(job);
        if (res == null) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        return new ResponseEntity<>(res, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<JobApplication>> getAll() {
        List<JobApplication> res = jobApplicationService.getAll();
        if (res.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(res, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        JobApplication res = jobApplicationService.getById(id);
        if (res == null) {
            return new ResponseEntity<>("Job application not found",HttpStatus.NOT_FOUND);
        }
        else{
        return new ResponseEntity<>(res, HttpStatus.OK);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<JobApplication> update(
            @RequestBody JobApplication job,
            @PathVariable Long id) {

        JobApplication res = jobApplicationService.update(job, id);
        if (res == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(res, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Boolean> delete(@PathVariable Long id) {
        Boolean res = jobApplicationService.delete(id);
        if (res) {
            return new ResponseEntity<>(true, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}
