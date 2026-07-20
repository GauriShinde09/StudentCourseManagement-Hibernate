package com.dao;

import java.util.List;

import com.entity.Student;

public interface StudentDAO {

	   void addStudent(Student student);
	   List<Student> viewAllStudent();
	   Student searchStudent(int studentId);

		void updateStudent(Student student);

		Student deleteStudent(int studentId);
}
