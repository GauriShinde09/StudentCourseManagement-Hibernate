package com.main;

import java.util.List;
import java.util.Scanner;

import com.dao.CourseDAO;
import com.dao.CourseDaoImpl;
import com.dao.StudentDAO;
import com.dao.StudentDaoImpl;
import com.entity.Course;
import com.entity.Student;

public class StudentCourseApp {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		

		CourseDAO cdao = new CourseDaoImpl();
		StudentDAO sdao = new StudentDaoImpl();
		
		while(true) {
			System.out.println("\n===== Student Course Management System =====");
			System.out.println("1. Add Course");
			System.out.println("2. View Courses");
			System.out.println("3. Add Student");
			System.out.println("4. View Students");
			System.out.println("5. Search Student");
			System.out.println("6. Update Student");
			System.out.println("7. Delete Student");
			System.out.println("8. Exit");

			System.out.print("Enter Choice : ");
			int choice = sc.nextInt();
			
			switch(choice) {
			case 1:

				Course course = new Course();

				System.out.print("Enter Course Name : ");
				course.setCoursename(sc.next());

				System.out.print("Enter Duration : ");
				course.setDuration(sc.nextInt());

				System.out.print("Enter Fees : ");
				course.setFees(sc.nextInt());

				cdao.addCourse(course);

				break;

			case 2:

				List<Course> courses = cdao.viewAllCourses();

				for (Course c : courses) {
					System.out.println(c);
				}

				break;

			case 3:

				Student student = new Student();

				System.out.print("Enter Student Name : ");
				student.setStudentName(sc.next());

				System.out.print("Enter Email : ");
				student.setEmail(sc.next());

				System.out.print("Enter Phone : ");
				student.setPhone(sc.nextLong());

				System.out.print("Enter Course ID : ");
				int courseId = sc.nextInt();

				Course c = cdao.searchCourse(courseId);

				student.setCourse(c);

				sdao.addStudent(student);

				break;

			case 4:

				List<Student> students = sdao.viewAllStudent();

				for (Student s : students) {
					System.out.println(s);
				}

				break;

			case 5:

				System.out.print("Enter Student ID : ");
				int sid = sc.nextInt();

				System.out.println(sdao.searchStudent(sid));

				break;

			case 6:

				System.out.print("Enter Student ID : ");
				int id = sc.nextInt();

				Student st = sdao.searchStudent(id);

				System.out.print("Enter New Name : ");
				st.setStudentName(sc.next());

				System.out.print("Enter New Email : ");
				st.setEmail(sc.next());

				System.out.print("Enter New Phone : ");
				st.setPhone(sc.nextLong());

				sdao.updateStudent(st);

				break;

			case 7:

				System.out.print("Enter Student ID : ");
				int deleteId = sc.nextInt();

				sdao.deleteStudent(deleteId);

				break;

			case 8:

				System.out.println("Thank You...");
				sc.close();
				System.exit(0);

			default:

				System.out.println("Invalid Choice");

			}
		}
		
	}

}
