package com.frontEnd;

import com.controller.StudentController;
import com.entity.Department;
import com.entity.Student;

public class StudFrontEnd {
	public static void main(String[] args) {
		Department department = new Department();
		department.setDname("entc");

		StudentController stdc = new StudentController();

		String msg = stdc.setDepartment(department);
		System.out.println(msg);

		Student student = new Student();
		student.setSname("siddhi");
		student.setLocation("pune");
		student.setAge(21);
		student.setDepartment(department);

		String msg1 = stdc.setStudentDetail(student);
		System.out.println(msg1);
		
		String msg2 =stdc.getDnameAndSnameByMapping();
		System.out.println(msg2);

	}
}
