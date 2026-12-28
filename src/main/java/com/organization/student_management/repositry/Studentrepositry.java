package com.organization.student_management.repositry;

import org.springframework.data.jpa.repository.JpaRepository;

import com.organization.student_management.entity.Student;

public interface Studentrepositry extends JpaRepository<Student, Integer> {

}
