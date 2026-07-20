package com.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="course")
public class Course {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private int courseId;

@Column(name="coursename")
private String coursename;
@Column(name="duration")
private int duration;

@Column(name="fees")
private int fees;
@OneToMany(mappedBy = "course", cascade = CascadeType.ALL)
private List<Student> students = new ArrayList<>();
public Course() {
	super();
	// TODO Auto-generated constructor stub
}
public Course( String coursename, int duration, int fees, List<Student> students) {
	super();
	
	this.coursename = coursename;
	this.duration = duration;
	this.fees = fees;
	this.students = students;
}
public int getCourseId() {
	return courseId;
}
public void setCourseId(int courseId) {
	this.courseId = courseId;
}
public String getCoursename() {
	return coursename;
}
public void setCoursename(String coursename) {
	this.coursename = coursename;
}
public int getDuration() {
	return duration;
}
public void setDuration(int duration) {
	this.duration = duration;
}
public int getFees() {
	return fees;
}
public void setFees(int fees) {
	this.fees = fees;
}
public List<Student> getStudents() {
	return students;
}
public void setStudents(List<Student> students) {
	this.students = students;
}
@Override
public String toString() {
	return "Course [courseId=" + courseId + ", coursename=" + coursename + ", duration=" + duration + ", fees=" + fees
			+ "  ]";
}


}
