package com.examly.springapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class JobPosition {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long positionId;
    private String positionTitle;
    private String description;
    private String location;
    private String experienceRequired;
    private int openings;
    @ManyToOne
    @JoinColumn(name="department_id")
    Department department;

    public JobPosition(){

    }
    public JobPosition(String positionTitle, String description, String location, String experienceRequired, int openings,Department department) {
this.positionTitle = positionTitle;
this.description = description;
this.location = location;
this.experienceRequired = experienceRequired;
this.openings = openings;
this.department=department;
}
    public long getPositionId() {
        return positionId;
    }
    public void setPositionId(long positionId) {
        this.positionId = positionId;
    }
    public String getpositionTitle() {
        return positionTitle;
    }
    public void setpositionTitle(String positionTitle) {
        this.positionTitle = positionTitle;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public String getLocation() {
        return location;
    }
    public void setLocation(String location) {
        this.location = location;
    }
    public String getExperienceRequired() {
        return experienceRequired;
    }
    public void setExperienceRequired(String experienceRequired) {
        this.experienceRequired = experienceRequired;
    }
    public int getOpenings() {
        return openings;
    }
    public void setOpenings(int openings) {
        this.openings = openings;
    }
    public Department getDepartment() {
        return department;
    }
    public void setDepartment(Department department) {
        this.department = department;
    }
   

    

}
