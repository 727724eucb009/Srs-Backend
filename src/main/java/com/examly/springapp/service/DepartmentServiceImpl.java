package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Department;
import com.examly.springapp.repository.DepartmentRepository;

@Service
public class DepartmentServiceImpl implements DepartmentService {
@Autowired
DepartmentRepository deprepo;

   public Department create(Department department) {
           return  deprepo.save(department);
           
   }
   public List<Department> getAll(){
        return deprepo.findAll();
    }
    public Department getById(Long id){
        Optional<Department> res=deprepo.findById(id);
        if(res.isPresent()){
            return res.get();
        }
        else{
            return null;
        }
    }
    public Department update(Department department,Long id){
        if(deprepo.existsById(id)){
            department.setDepartmentId(id);
            return deprepo.save(department);
        }
        else{
            return null;
        }
    }
    public Boolean delete(Long id){
        Optional<Department> res=deprepo.findById(id);
        if(res.isPresent()){
             deprepo.delete(res.get());
             return true;
        }
        else{
            return false;
        }
    }
 public Page<Department> pages(int pageno,int pageSize){
        return deprepo.findAll(PageRequest.of(pageno, pageSize));
    }


  

}
