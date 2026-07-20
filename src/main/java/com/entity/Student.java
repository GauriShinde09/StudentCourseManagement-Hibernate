package com.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="student")
public class Student {
	 @Id
	 @GeneratedValue(strategy = GenerationType.IDENTITY)
	private int studentId;
	 
	   @Column(name = "studentname")
	 private String studentName;
	 
	 private String email;
	 
	 private long phone;
	 
	 
	 @ManyToOne
	 @JoinColumn(name="courseId")
	 private Course course;


	 public Student() {
		super();
		// TODO Auto-generated constructor stub
	 }


	 public Student(String studentName, String email, long phone, Course course) {
		super();
		this.studentName = studentName;
		this.email = email;
		this.phone = phone;
		this.course = course;
	 }


	 public int getStudentId() {
		 return studentId;
	 }


	 public void setStudentId(int studentId) {
		 this.studentId = studentId;
	 }


	 public String getStudentName() {
		 return studentName;
	 }


	 public void setStudentName(String studentName) {
		 this.studentName = studentName;
	 }


	 public String getEmail() {
		 return email;
	 }


	 public void setEmail(String email) {
		 this.email = email;
	 }


	 public long getPhone() {
		 return phone;
	 }


	 public void setPhone(long l) {
		 this.phone = l;
	 }


	 public Course getCourse() {
		 return course;
	 }


	 public void setCourse(Course course) {
		 this.course = course;
	 }


	 @Override
	 public String toString() {
	 	return "Student [studentId=" + studentId
	 			+ ", studentName=" + studentName
	 			+ ", email=" + email
	 			+ ", phone=" + phone
	 			+ ", courseId=" + (course != null ? course.getCourseId() : null)
	 			+ "]";
	 }
	 

}
