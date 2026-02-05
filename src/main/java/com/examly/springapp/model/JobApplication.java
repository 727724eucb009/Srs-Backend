package com.examly.springapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class JobApplication {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long applicationId;
    private String coverLetter;
    private String resumeUrl;
    private String status;
    private String priority;
    @ManyToOne
    @JoinColumn(name="user_id")
    User user;
    @ManyToOne
    @JoinColumn(name="job_position_id")
    JobPosition jobPosition;
    public JobApplication(){
        
    }
    public JobApplication(String coverLetter, String resumeUrl, String status, String priority, User user,
            JobPosition jobPosition) {
        this.coverLetter = coverLetter;
        this.resumeUrl = resumeUrl;
        this.status = status;
        this.priority = priority;
        this.user = user;
        this.jobPosition = jobPosition;
    }
    public Long getApplicationId() {
        return applicationId;
    }
    public void setApplicationId(Long applicationId) {
        this.applicationId = applicationId;
    }
    public String getCoverLetter() {
        return coverLetter;
    }
    public void setCoverLetter(String coverLetter) {
        this.coverLetter = coverLetter;
    }
    public String getResumeUrl() {
        return resumeUrl;
    }
    public void setResumeUrl(String resumeUrl) {
        this.resumeUrl = resumeUrl;
    }
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
    public String getPriority() {
        return priority;
    }
    public void setPriority(String priority) {
        this.priority = priority;
    }
    public User getUser() {
        return user;
    }
    public void setUser(User user) {
        this.user = user;
    }
    public JobPosition getJobPosition() {
        return jobPosition;
    }
    public void setJobPosition(JobPosition jobPosition) {
        this.jobPosition = jobPosition;
    }
    
    


    



}
