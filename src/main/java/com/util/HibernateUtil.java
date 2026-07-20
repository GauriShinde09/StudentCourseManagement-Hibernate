package com.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.entity.Course;
import com.entity.Student;



public class HibernateUtil {

	private static SessionFactory factory =
			new Configuration()
			.configure("hibernate.cfg.xml")
			.addAnnotatedClass(Student.class)
			.addAnnotatedClass(Course.class)
			.buildSessionFactory();

	public static SessionFactory getFactoryObject() {
		return factory;
	}

	public static void closeObject() {
		factory.close();
	}
}