package com.controller;

import com.entity.Department;
import com.entity.Student;
import com.service.StudentService;

public class StudentController {
	StudentService stds = new StudentService();

	public String setDepartment(Department department) {
		String msg = stds.setDepartment(department);
		return msg;
	}

	public String setStudentDetail(Student student) {
		String msg = stds.setStudentDetails(student);
		return msg;
	}

	public String getDnameAndSnameByMapping() {
		String msg = stds.getDnameAndSnameByMapping();
		return msg;
	}

}
