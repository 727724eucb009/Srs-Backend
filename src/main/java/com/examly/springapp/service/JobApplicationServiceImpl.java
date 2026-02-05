package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.JobApplication;
import com.examly.springapp.repository.JobApplicationRepository;

@Service
public class JobApplicationServiceImpl implements JobApplicationService {
    @Autowired
    JobApplicationRepository jobApplicationRepository;

    public JobApplication create(JobApplication jobApplication){
        try{
            return jobApplicationRepository.save(jobApplication);
        }
        catch(Exception e){
            return null;
        }
    }
    public List<JobApplication> getAll(){
        return jobApplicationRepository.findAll();
    }
    public JobApplication getById(Long id){
        Optional<JobApplication> res=jobApplicationRepository.findById(id);
        if(res.isPresent()){
            return res.get();
        }
        else{
            return null;
        }
    }
    public JobApplication update(JobApplication job,Long id){
        if(jobApplicationRepository.existsById(id)){
            job.setApplicationId(id);
            return jobApplicationRepository.save(job);
        }
        else{
            return null;
        }
    }
    public Boolean delete(Long id){
        Optional<JobApplication> res=jobApplicationRepository.findById(id);
        if(res.isPresent()){
             jobApplicationRepository.delete(res.get());
             return true;
        }
        else{
            return false;
        }
    }
}
