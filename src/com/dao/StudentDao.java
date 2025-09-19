package com.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import com.configuration.HBConfiguration2;
import com.entity.Department;
import com.entity.Student;

public class StudentDao {
	SessionFactory factory = HBConfiguration2.setConfiguration();

	public boolean setDepartment(Department department) {
		Session session = factory.openSession();
		session.save(department);
		session.beginTransaction().commit();
		session.close();
		return true;
	}

	public boolean setStudentDetails(Student student) {
		Session session = factory.openSession();
		session.save(student);
		session.beginTransaction().commit();
		session.close();
		return true;
	}

	public Student getDnameAndSnameByMapping() {
		Session session = factory.openSession();
		Student slist = session.get(Student.class, 2);
		return slist;

	}

}
