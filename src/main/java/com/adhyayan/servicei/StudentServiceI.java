package com.adhyayan.servicei;

import java.util.List;

import com.adhyayan.model.Student;

public interface StudentServiceI {
	
	public void saveData(Student s);
	public List<Student> getAllData();
	
	public void deleteData(int rollno);
	
	public Student getStudentbyrollno(int rollno);
	
	public Student studentLogin(String username, String password);

}
