package com.adhyayan.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.adhyayan.model.Student;
import com.adhyayan.servicei.StudentServiceI;

@CrossOrigin("*")
@RestController
public class LoginController {

    @Autowired
    StudentServiceI studentServiceI;
    
    @GetMapping("/getAllData") //get all data
    public List<Student> getAllData()
    {
    	List<Student> allDATA= studentServiceI.getAllData();
    	return allDATA;
    }
    
    @GetMapping("/getByRollNo/{rollno}")  //get single data
    public Student getSingleData(@PathVariable int rollno)
    {
    	Student s1= studentServiceI.getStudentbyrollno(rollno);
    	return s1;
    }
     
    //insert data
    @PostMapping("/addrecord")
    public Student addnewRecord(@RequestBody Student s)
    {
    	studentServiceI.saveData(s);
    	return s;
    }
    
    //delete data
    @DeleteMapping("/delete/{rollno}")
    public String removeData(@PathVariable int rollno)
    {
    	studentServiceI.deleteData(rollno);
    	return "Record Deleted successfully";
    }
    
    @PutMapping("/update/{rollno}")
    public Student updateData(@PathVariable int rollno,@RequestBody Student s)
    {
    	Student existData= studentServiceI.getStudentbyrollno(rollno);
    	
    	existData.setName(s.getName());
    	existData.setEmail(s.getEmail());
    	existData.setContact(s.getContact());
    	existData.setMarks(s.getMarks());
    	existData.setUsername(s.getUsername());
    	existData.setPassword(s.getPassword());
    	studentServiceI.saveData(existData);
    
    	
    	return s;
    }
    
  //getdataby username and password
    @GetMapping("/login/{username}/{password}")
    public Student login(@PathVariable String username,@PathVariable String password) {
    	
    	Student stud= studentServiceI.studentLogin(username, password);
    	return stud;
    	
    }

    
}
