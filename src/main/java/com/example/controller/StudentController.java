package com.example.controller;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.entity.Student;
import com.example.service.StudentService;

@RestController
@RequestMapping("/student-base")
public class StudentController {

	@Autowired
	StudentService studentService;
	
//	post 
	@PostMapping("/poststudent")
	public Student addStudent(@RequestBody Student student) {
		  System.out.println("Received student: " + student);
		return studentService.addStudent(student);
	}
//	update
	@PutMapping("/updatestudent")
	public Student updateStudent(@PathVariable long id ,@RequestBody Student student) {
		 System.out.println("update student by id:"+id+",new data:"+student);
		return studentService.updateStudent(id, student);
	}
//	get student by id 
	@GetMapping("/getstudentbyid")
	public Optional<Student> getbyidStudent(@PathVariable long id ) {
		  System.out.println("Specific Student get by id: " + id);
		return studentService.getByIdStudent(id);
	}
//  get 
	@GetMapping("/getallstudent")
	public List<Student> getStudent(){
		System.out.println("Fetching All Students");
		return studentService.getStudent();
	}
//	delete
	@DeleteMapping("/deletestudent")
	public void deleteStudent(@PathVariable long id) {
		   System.out.println("Deleting student with ID: " + id);
		studentService.deleteStudent(id);
	}
}