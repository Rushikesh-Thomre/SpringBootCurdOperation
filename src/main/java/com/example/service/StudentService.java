package com.example.service;

import java.util.List;
import java.util.Optional;

import com.example.entity.Student;

public interface StudentService {

//  post 
	public Student addStudent(Student student);
//	update
	public Student updateStudent(long id , Student student);
//  get by id 
	public Optional<Student> getByIdStudent(long id);
//	get
	public List<Student> getStudent();
//	delete
	public void deleteStudent(long id);
}
