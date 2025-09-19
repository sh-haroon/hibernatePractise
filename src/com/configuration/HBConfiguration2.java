package com.configuration;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.entity.Department;
import com.entity.Employee;
import com.entity.Student;

public final class HBConfiguration2 {

	public static final SessionFactory setConfiguration() {

		Configuration cfg = new Configuration();
		cfg.configure("hibernate.cfg2.xml");
		cfg.addAnnotatedClass(Department.class);
		cfg.addAnnotatedClass(Student.class);
		SessionFactory factory = cfg.buildSessionFactory();
		return factory;
	}
}
