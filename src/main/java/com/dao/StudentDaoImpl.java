package com.dao;

import java.util.List;

import org.hibernate.Session;

import com.entity.Student;
import com.exception.StudentNotFoundException;
import com.util.HibernateUtil;

public class StudentDaoImpl implements StudentDAO {

	@Override
	public void addStudent(Student student) {

		Session session = HibernateUtil.getFactoryObject().openSession();

		try {

			session.beginTransaction();

			session.persist(student);

			session.getTransaction().commit();

			System.out.println("Student added successfully.");

		} catch (Exception e) {

			if (session.getTransaction() != null)
				session.getTransaction().rollback();

			System.out.println(e.getMessage());

		} finally {

			session.close();

		}

	}

	@Override
	public List<Student> viewAllStudent() {

		Session session = HibernateUtil.getFactoryObject().openSession();

		try {

			return session.createQuery("FROM Student", Student.class)
					.getResultList();

		} finally {

			session.close();

		}

	}

	@Override
	public Student searchStudent(int studentId) {

		Session session = HibernateUtil.getFactoryObject().openSession();

		try {

			Student student = session
					.createQuery("FROM Student WHERE studentId=:id", Student.class)
					.setParameter("id", studentId)
					.uniqueResult();

			if (student == null) {
				throw new StudentNotFoundException("Student not found with ID : " + studentId);
			}

			return student;

		} finally {

			session.close();

		}

	}

	@Override
	public void updateStudent(Student student) {

		Session session = HibernateUtil.getFactoryObject().openSession();

		try {

			Student existingStudent = session
					.createQuery("FROM Student WHERE studentId=:id", Student.class)
					.setParameter("id", student.getStudentId())
					.uniqueResult();

			if (existingStudent == null) {
				throw new StudentNotFoundException(
						"Student not found with ID : " + student.getStudentId());
			}

			session.beginTransaction();

			session.merge(student);

			session.getTransaction().commit();

			System.out.println("Student updated successfully.");

		} catch (Exception e) {

			if (session.getTransaction() != null)
				session.getTransaction().rollback();

			System.out.println(e.getMessage());

		} finally {

			session.close();

		}

	}

	@Override
	public Student deleteStudent(int studentId) {

		Session session = HibernateUtil.getFactoryObject().openSession();

		try {

			Student student = session
					.createQuery("FROM Student WHERE studentId=:id", Student.class)
					.setParameter("id", studentId)
					.uniqueResult();

			if (student == null) {
				throw new StudentNotFoundException("Student not found with ID : " + studentId);
			}

			session.beginTransaction();

			session.remove(student);

			session.getTransaction().commit();

			System.out.println("Student deleted successfully.");

			return student;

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