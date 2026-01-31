package com.adhyayan.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.adhyayan.model.Student;
import com.adhyayan.repository.StudentRepository;
import com.adhyayan.servicei.StudentServiceI;

@Service
public class StudentServiceImpl implements StudentServiceI {
	@Autowired
	StudentRepository studentRepository;

	@Override
	public void saveData(Student s) {
		System.out.println("In service....");
		System.out.println(s);
		studentRepository.save(s);
		
	}

	@Override
	public List<Student> getAllData() {
		List<Student> stList=(List<Student>)studentRepository.findAll();
		System.out.println("In service....");
		System.out.println(stList);
		return stList;
	}
	
	@Override
	public void deleteData(int rollno) {
		studentRepository.deleteById(rollno);
		
	}
	
	@Override
	public Student getStudentbyrollno(int rollno) {
		Student st=studentRepository.findById(rollno).get();
		return st;
	}
	
	@Override
	public Student studentLogin(String username, String password) {
		
		return studentRepository.findByUsernameAndPassword(username, password);
	}

}
