package com.organization.student_management.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.organization.student_management.entity.Student;
import com.organization.student_management.service.Studentservice;
@RestController
@RequestMapping("students")
public class Studentcontroller {
	private Studentservice studentservice;

	public Studentcontroller(Studentservice studentservice) {
		this.studentservice = studentservice;
	}
	@PostMapping
	public Student createStudent( @RequestBody Student student) {
		System.out.println("Student object: " + student);
		System.out.println("Name: " + student.getName());
		System.out.println("Email: " + student.getEmail());
		System.out.println("Course: " + student.getCourse());
		System.out.println("Marks: " + student.getMarks());
		return studentservice.createStudent(student);
	}
	@GetMapping
	public List<Student> getAllStudents() {
	    return studentservice.getAllStudents();
	}
	@GetMapping("/{id}")
	public Student getStudentByID(@PathVariable int id) {
		return studentservice.getStudentByID(id);
	}
	@DeleteMapping("/{id}")
	public String DeleteByID(@PathVariable int id) {
		studentservice.deleteByID(id);
		return "student deleted successfully";
		
	}
	

}
