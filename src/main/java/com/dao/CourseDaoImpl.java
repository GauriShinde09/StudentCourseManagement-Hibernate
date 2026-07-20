package com.dao;

import java.util.List;

import org.hibernate.Session;

import com.entity.Course;
import com.exception.CourseAlreadyExistsException;
import com.exception.CourseNotFoundException;
import com.util.HibernateUtil;

public class CourseDaoImpl implements CourseDAO {

    @Override
    public void addCourse(Course course) {

        Session session = HibernateUtil.getFactoryObject().openSession();

        try {

            // Optional duplicate check
            if (course.getCourseId() != 0) {
                Course existingCourse = session.find(Course.class, course.getCourseId());

                if (existingCourse != null) {
                    throw new CourseAlreadyExistsException(
                            "Course already exists with ID : " + course.getCourseId());
                }
            }

            session.beginTransaction();

            session.persist(course);

            session.getTransaction().commit();

            System.out.println("Course added successfully.");

        } catch (Exception e) {

            if (session.getTransaction() != null)
                session.getTransaction().rollback();

            System.out.println(e.getMessage());

        } finally {

            session.close();

        }

    }

    @Override
    public List<Course> viewAllCourses() {

        Session session = HibernateUtil.getFactoryObject().openSession();

        try {

        	return session.createQuery("FROM Course", Course.class)
                    .getResultList();

        } finally {

            session.close();

        }

    }

    @Override
    public Course searchCourse(int courseId) {

        Session session = HibernateUtil.getFactoryObject().openSession();

        try {
        	Course course = session
        	        .createQuery("FROM Course WHERE courseId = :id", Course.class)
        	        .setParameter("id", courseId)
        	        .uniqueResult();
            if (course == null) {
                throw new CourseNotFoundException(
                        "Course not found with ID : " + courseId);
            }

            return course;

        } finally {

            session.close();

        }

    }

    @Override
    public void updateCourse(Course course) {

        Session session = HibernateUtil.getFactoryObject().openSession();

        try {

        	Course existingCourse = session
        	        .createQuery("FROM Course WHERE courseId = :id", Course.class)
        	        .setParameter("id", course.getCourseId())
        	        .uniqueResult();

            if (existingCourse == null) {
                throw new CourseNotFoundException(
                        "Course not found with ID : " + course.getCourseId());
            }

            session.beginTransaction();

            session.merge(course);

            session.getTransaction().commit();

            System.out.println("Course updated successfully.");

        } catch (Exception e) {

            if (session.getTransaction() != null)
                session.getTransaction().rollback();

            System.out.println(e.getMessage());

        } finally {

            session.close();

        }

    }

    @Override
    public Course deleteCourse(int courseId) {

        Session session = HibernateUtil.getFactoryObject().openSession();

        try {

        	Course course = session
        	        .createQuery("FROM Course WHERE courseId = :id", Course.class)
        	        .setParameter("id", courseId)
        	        .uniqueResult();

            if (course == null) {
                throw new CourseNotFoundException(
                        "Course not found with ID : " + courseId);
            }

            session.beginTransaction();

            session.remove(course);

            session.getTransaction().commit();

            System.out.println("Course deleted successfully.");

            return course;

        } catch (Exception e) {

            if (session.getTransaction() != null)
                session.getTransaction().rollback();

            System.out.println(e.getMessage());

            return null;

        } finally {

            session.close();

        }

    }

}