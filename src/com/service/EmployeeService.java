package com.service;

import java.util.ArrayList;
import java.util.List;

import com.dao.EmployeeDAO;
import com.entity.Employee;

public class EmployeeService {
	EmployeeDAO empd = new EmployeeDAO();

	public String insertValues(Employee employee) {
		boolean check = empd.insertValues(employee);

		if (check) {
			return "Data Inserted Successfuly!!!";
		} else {
			return "Sorry.......!!!!!!!\nData Insertion Unsuccessful!!!";
		}

	}

	public List totalExpenses() {
		List expenses = empd.totalExpenses();
		return expenses;
	}

	public List maxSalaryFromProfile(Employee employee) {
		List maxSalFromProfile = empd.maxSalaryFromProfile(employee);
		System.out.println("Max Salary from Profile : " + employee.getProfile());
		return maxSalFromProfile;
	}

	public List avgExperience() {
		List avgExperience = empd.avgExperience();
		System.out.println("Average Experience of Employees : ");
		return avgExperience;
	}

	public ArrayList<String> getNameOfHighestPaid() {

		List<Employee> list = empd.getNameOfHighestPaid();
		ArrayList<String> name = new ArrayList<String>();
		for (Employee employee : list) {
			String names = employee.getName();
			name.add(names);

		}
		System.out.println("Name Of Highest Paid : ");
		return name;

	}

	public ArrayList<Comparable> getNameAndExpeOfLowestPaid() {

		List<Employee> list = empd.getNameAndExpeOfLowestPaid();
		ArrayList<Comparable> name1 = new ArrayList<Comparable>();
		for (Employee employee : list) {
			String names = employee.getName();
			int experience = employee.getExperience();
			name1.add(names);
			name1.add(experience);

		}
		System.out.println("Name Of lowet Paid and experience of him/her : ");
		return name1;

	}

	public List employeeCount() {
		List count = empd.employeeCount();
		System.out.println("THE TOTAL COUNT OF EMPLOYEE : ");
		return count;
	}

	public ArrayList<String> employeeSalaryGTFromProfile(Employee employee1) {
		List<Employee> list = empd.employeeSalaryGTFromProfile(employee1);
		ArrayList<String> elist = new ArrayList<String>();
		for (Employee employee : list) {
			System.out.println("Employee from " + employee1.getProfile() + " having salary greater than "
					+ employee1.getSalary() + " is : ");
			String name = employee.getName();
			elist.add(name);
		}

		return elist;

	}

	public String setEmpNameAndProfile(Employee employee2) {
		List<Employee> list = empd.setEmpNameAndProfile(employee2);
		boolean check = false;
		for (Employee employee3 : list) {
			if (employee2.getName().equals(employee3.getName())) {
				employee3.setProfile(employee2.getProfile());
				check = empd.updateValue(employee3);

			}
		}
		if (check) {
			return "Update success!!";
		} else {
			return "Something went wrong!!!";
		}

	}

	public double secHighestSalary() {
		List<Employee> list = empd.secHighestSalary();
		double maxSalary = 0;
		for (Employee employee : list) {
			maxSalary = employee.getSalary();
		}
		List<Employee> list1 = empd.secMaxValue(maxSalary);
		double secMax = 0;
		for (Employee employee : list1) {
			secMax = employee.getSalary();

		}
		return secMax;
	}

	public double secLowestSalary() {
		List<Employee> list = empd.secLowestSalary();
		double minSalary = 0;
		for (Employee employee : list) {
			minSalary = employee.getSalary();
		}
		List<Employee> list1 = empd.secMinValue(minSalary);
		double secLow = 0;
		for (Employee employee : list1) {
			secLow = employee.getSalary();

		}
		return secLow;
	}

	public double avgSalaryByDepartment(Employee employee3) {
		List<Double> list = empd.avgSalaryByDepartment(employee3);
		for (Double employee : list) {

			return employee;

		}
		return 0;

	}

	public ArrayList lowestExperience() {
		List<Employee> list = empd.lowestExperience();
		ArrayList name1 = new ArrayList();
		for (Employee employee : list) {
			String names = employee.getName();
			double salary = employee.getSalary();
			name1.add(names);
			name1.add(salary);

		}
		System.out.println("Name and salary of person with lowest Experience : ");
		return name1;

	}

	public String lowestAgeWithMaxSalary() {
		List<Employee> list = empd.lowestAgeWithMaxSalary();
		String name = null;
		for (Employee employee : list) {
			name = employee.getName();
		}
		return "Employee with lowest age with max Salary : " + name;

	}

	public String removeAll() {
		List<Employee> employee = empd.removeAll();
		boolean check = false;
		for (Employee employee2 : employee) {
			check = empd.delete(employee2);
		}
		if (check) {
			return "Delete success!!";
		} else {
			return "Something went wrong!!!";
		}
	}
}
