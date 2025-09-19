package com.service;

import com.dao.StudentDao;
import com.entity.Department;
import com.entity.Student;

public class StudentService {
	StudentDao stdd = new StudentDao();

	public String setDepartment(Department department) {
		boolean check = stdd.setDepartment(department);
		if (check == true) {
			return "added successfully...!!!";
		} else {
			return "Something went wrong...!!!";
		}
	}

	public String setStudentDetails(Student student) {
		boolean check = stdd.setStudentDetails(student);
		if (check == true) {
			return "added successfully...!!!";
		} else {
			return "Something went wrong...!!!";
		}
	}

	public String getDnameAndSnameByMapping() {
		Student stud = stdd.getDnameAndSnameByMapping();
        boolean check = false;
		String studName = stud.getSname();
		String studDepartment = stud.getDepartment().getDname();
		System.out.println("Student Name : " + studName);
		System.out.println("Student Department Name : " + studDepartment);
        check = true;
        if(check == true) {
        	return "Success....!!!";
        }else {
        	return "Something went wrong...!!!";
        }

	}

}
