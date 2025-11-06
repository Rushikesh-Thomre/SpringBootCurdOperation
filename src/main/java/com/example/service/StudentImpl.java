package com.example.service;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.entity.Student;
import com.example.repository.StudentRepository;

@Service
public class StudentImpl implements StudentService{

	@Autowired
	StudentRepository studentRepository;
	
//	insert student
	@Override
	public Student addStudent(Student student) {
		return studentRepository.save(student);
	}

//	update student
	@Override
	public Student updateStudent(long id, Student student) {
		Optional<Student> optionalstudent =studentRepository.findById(id);
		if(optionalstudent.isPresent()) {
			Student existing = optionalstudent.get();
			existing.setAge(student.getAge());
			existing.setName(student.getName());
			return studentRepository.save(existing);
		}else {
			return null ;
		}
	}

//	find student by id 
	@Override
	public Optional<Student> getByIdStudent(long id) {
		return studentRepository.findById(id);
	}

//	get all student
	@Override
	public List<Student> getStudent() {
	return studentRepository.findAll();
	}

//	delete student
	@Override
	public void deleteStudent(long id) {
		 studentRepository.deleteById(id);
	}

}
