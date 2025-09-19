package com.controller;

import java.util.ArrayList;
import java.util.List;

import com.entity.Employee;
import com.service.EmployeeService;

public class EmployeeController {
	EmployeeService serv = new EmployeeService();

	public String insertValues(Employee employee) {
		String msg = serv.insertValues(employee);
		return msg;
	}

	public List totalExpenses() {
		List msg = serv.totalExpenses();
		return msg;
	}

	public List maxSalaryFromProfile(Employee employee) {
		List msg = serv.maxSalaryFromProfile(employee);
		return msg;

	}

	public List avgExperience() {
		List msg = serv.avgExperience();
		return msg;
	}

	public ArrayList<String> getNameOfHighestPaid() {
		ArrayList<String> msg = serv.getNameOfHighestPaid();
		return msg;
	}

	public ArrayList<Comparable> getNameAndExpeOfLowestPaid() {
		ArrayList<Comparable> list = serv.getNameAndExpeOfLowestPaid();
		return list;
	}

	public List employeeCount() {
		List employeeCount = serv.employeeCount();
		return employeeCount;
	}

	public List employeeSalaryGTFromProfile(Employee employee1) {
		List name = serv.employeeSalaryGTFromProfile(employee1);
		return name;
	}

	public String setEmpNameAndProfile(Employee employee2) {
		String msg = serv.setEmpNameAndProfile(employee2);
		return msg;
	}

	public double secHighestSalary() {
		double secMax = serv.secHighestSalary();
		return secMax;
	}

	public double secLowestSalary() {
		double secLow = serv.secLowestSalary();
		return secLow;
	}

	public double avgSalaryByDepartment(Employee employee3) {
		double avgSalary = serv.avgSalaryByDepartment(employee3);
		return avgSalary;
	}

	public ArrayList lowestExperirence() {
		ArrayList list = serv.lowestExperience();
		return list;
	}

	public String lowestAgeWithMaxSalary() {
		String msg = serv.lowestAgeWithMaxSalary();
		return msg;
	}

	public String removeAll() {
		String msg = serv.removeAll();
		return msg;
	}

}
