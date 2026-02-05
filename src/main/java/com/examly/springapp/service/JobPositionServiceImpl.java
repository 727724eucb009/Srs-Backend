package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Department;
import com.examly.springapp.model.JobPosition;
import com.examly.springapp.repository.DepartmentRepository;
import com.examly.springapp.repository.JobPositionRepository;

@Service
public class JobPositionServiceImpl implements JobPositionService{
    @Autowired
    JobPositionRepository jobPositionRepository;
  @Autowired
  DepartmentRepository departmentRepository;

    public JobPosition create(JobPosition jobPosition) {
        if (jobPosition.getDepartment() != null) {
            Optional<Department> dep = departmentRepository.findById(jobPosition.getDepartment().getDepartmentId());
            dep.ifPresent(jobPosition::setDepartment); // set managed entity
        }
        return jobPositionRepository.save(jobPosition);
    }
    public List<JobPosition> getAll(){
        return jobPositionRepository.findAll();
    }
    public JobPosition getById(Long id){
        Optional<JobPosition> res=jobPositionRepository.findById(id);
        if(res.isPresent()){
            return res.get();
        }
        else{
            return null;
        }
    }
    public JobPosition update(JobPosition jobPosition,Long id){
        if(jobPositionRepository.existsById(id)){
            jobPosition.setPositionId(id);
            return jobPositionRepository.save(jobPosition);
        }
        else{
            return null;
        }
    }
    public Boolean delete(Long id){
        Optional<JobPosition> res=jobPositionRepository.findById(id);
        if(res.isPresent()){
             jobPositionRepository.delete(res.get());
             return true;
        }
        else{
            return false;
        }
    }
      public List<JobPosition> searchByKeyword(String keyword) {
        return jobPositionRepository
                .findByPositionTitleContainingIgnoreCaseOrDescriptionContainingIgnoreCase(keyword, keyword);
    }
}
