package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Department;

import com.examly.springapp.service.DepartmentServiceImpl;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {

    @Autowired
    DepartmentServiceImpl departmentServiceImpl;

    // Create a new department
    @PostMapping()
    public ResponseEntity<Department> create(@RequestBody Department department) {
        Department dep = departmentServiceImpl.create(department);
        return new ResponseEntity<>(dep, HttpStatus.CREATED);
    }

    // Get all departments
    @GetMapping()
    public ResponseEntity<List<Department>> getAll() {
        List<Department> res = departmentServiceImpl.getAll();
        return new ResponseEntity<>(res, HttpStatus.OK);
    }

    // Get department by ID
    @GetMapping("/{id}")
    public ResponseEntity<Department> getById(@PathVariable Long id) {
        Department res = departmentServiceImpl.getById(id);
        if (res == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(res, HttpStatus.OK);
    }

    // Update a department
    @PutMapping("/{id}")
    public ResponseEntity<Department> update(@RequestBody Department department, @PathVariable Long id) {
        Department res = departmentServiceImpl.update(department, id);
        if (res == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(res, HttpStatus.OK);
    }

    // Delete a department
    @DeleteMapping("/{id}")
    public ResponseEntity<Boolean> delete(@PathVariable Long id) {
        Boolean res = departmentServiceImpl.delete(id);
        if (!res) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(true, HttpStatus.OK);
    }
     @GetMapping("/page/{pageno}/{pageSize}")
    public ResponseEntity<Page<Department>> pages(@PathVariable int pageno,@PathVariable int pageSize){
        Page<Department> res=departmentServiceImpl.pages(pageno,pageSize);
        return ResponseEntity.ok(res);
    }
}
