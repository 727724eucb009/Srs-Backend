package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;
import com.examly.springapp.model.JobPosition;
import com.examly.springapp.service.JobPositionServiceImpl;

@RestController
@RequestMapping("/api/job-positions")
public class JobPositionController {
    @Autowired
     JobPositionServiceImpl jobPositionServiceImpl;

     @PostMapping()
    public ResponseEntity<JobPosition> create(@RequestBody JobPosition jobPosition ) {
        JobPosition res=jobPositionServiceImpl.create(jobPosition);
        if(res==null){
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        else{
        return new ResponseEntity<>(res, HttpStatus.CREATED);
        }
    }

    @GetMapping()
    public ResponseEntity<List<JobPosition>> getAll() {
        List<JobPosition> res=jobPositionServiceImpl.getAll();
        if(res==null){
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        else{
        return new ResponseEntity<>(res, HttpStatus.OK);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<JobPosition> getById(@PathVariable Long id) {
        JobPosition res=jobPositionServiceImpl.getById(id);
        if(res==null){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        else{
        return new ResponseEntity<>(res, HttpStatus.OK);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<JobPosition> update(@RequestBody JobPosition jobPosition,@PathVariable Long id){
        JobPosition res=jobPositionServiceImpl.update(jobPosition,id);
        if(res==null){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        else{
        return new ResponseEntity<>(res, HttpStatus.OK);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Boolean> delete(@PathVariable Long id) {
        Boolean res=jobPositionServiceImpl.delete(id);
        if(res){
            return new ResponseEntity<>(true,HttpStatus.OK);
        }
        else{
        return new ResponseEntity<>( HttpStatus.NOT_FOUND);
        }
    }
     @GetMapping("/search/{keyword}")
    public ResponseEntity<List<JobPosition>> searchJobPositions(@PathVariable String keyword) {
        List<JobPosition> results = jobPositionServiceImpl.searchByKeyword(keyword);
        return ResponseEntity.ok(results);
    }
}
