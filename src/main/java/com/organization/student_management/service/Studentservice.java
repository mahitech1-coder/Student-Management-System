package com.organization.student_management.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.organization.student_management.entity.Student;
import com.organization.student_management.repositry.Studentrepositry;

@Service
public class Studentservice {
	private Studentrepositry studentrepositry;

	public Studentservice(Studentrepositry studentrepositry) {
		this.studentrepositry = studentrepositry;
	}
	public Student createStudent(Student student) {
	    return studentrepositry.save(student);
	}
	public List<Student> getAllStudents(){
		return studentrepositry.findAll();
	}
	public Student getStudentByID(int id) {
		return studentrepositry.findById(id).orElse(null);
	}
	public Student updateStudent(int id, Student student) {
	    student.setId(id);
	    return studentrepositry.save(student);
	}
	public void deleteByID(int id) {
		 studentrepositry.deleteById(id);
	}
	

}
