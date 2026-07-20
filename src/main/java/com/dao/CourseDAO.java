package com.dao;

import java.util.List;

import com.entity.Course;

public interface CourseDAO {
	
	void addCourse(Course course) ;
		 List<Course> viewAllCourses();

		    Course searchCourse(int courseId);

		    void updateCourse(Course course);

		    Course deleteCourse(int courseId);
	

}
