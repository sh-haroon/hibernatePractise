package com.frontEnd;

import java.util.ArrayList;
import java.util.List;

import com.controller.EmployeeController;
import com.entity.Employee;

public class FrontEnd {
	public static void main(String[] args) {

//		Employee employee = new Employee();
//		employee.setName("rani");
//		employee.setAge(43);
//		employee.setEmail("rani@gmail.com");
//		employee.setProfile("dev");
//		employee.setSalary(11000);
//		employee.setExperience(27);
//
//		Employee employee1 = new Employee();
//		employee1.setName("raj");
//		employee1.setAge(33);
//		employee1.setEmail("raj@gmail.com");
//		employee1.setProfile("test");
//		employee1.setSalary(21000);
//		employee1.setExperience(17);
//
//		Employee employee2 = new Employee();
//		employee2.setName("radha");
//		employee2.setAge(38);
//		employee2.setEmail("radha@gmail.com");
//		employee2.setProfile("test");
//		employee2.setSalary(26000);
//		employee2.setExperience(21);
//
//		Employee employee3 = new Employee();
//		employee3.setName("raj");
//		employee3.setAge(32);
//		employee3.setEmail("raj@gmail.com");
//		employee3.setProfile("dev");
//		employee3.setSalary(51000);
//		employee3.setExperience(12);
//
//		Employee employee4 = new Employee();
//		employee4.setName("john");
//		employee4.setAge(39);
//		employee4.setEmail("john@gmail.com");
//		employee4.setProfile("dev");
//		employee4.setSalary(51000);
//		employee4.setExperience(27);
//
//		EmployeeController emp = new EmployeeController();
//		String msg1 = emp.insertValues(employee);
//		String msg2 = emp.insertValues(employee1);
//		String msg3 = emp.insertValues(employee2);
//		String msg4 = emp.insertValues(employee3);
//		String msg5 = emp.insertValues(employee4);
//		System.out.println(msg1);
//		System.out.println(msg2);
//		System.out.println(msg3);
//		System.out.println(msg4);
//		System.out.println(msg5);

//		EmployeeController emp = new EmployeeController();
//		List totalExpenses = emp.totalExpenses();
//		System.out.println(totalExpenses);
//
//		Employee employee = new Employee();
//		employee.setProfile("test");
//		EmployeeController emp1 = new EmployeeController();
//		List maxSalFromProfile = emp1.maxSalaryFromProfile(employee);
//		System.out.println(maxSalFromProfile);
//
//		EmployeeController emp2 = new EmployeeController();
//		List avgExperience = emp2.avgExperience();
//		System.out.println(avgExperience);
//
//		EmployeeController emp3 = new EmployeeController();
//		ArrayList<String> getEmployeeName = emp3.getNameOfHighestPaid();
//		System.out.println(getEmployeeName);
//
//		EmployeeController emp4 = new EmployeeController();
//		ArrayList<Comparable> getNameAndExpeOfLowestPaid = emp4.getNameAndExpeOfLowestPaid();
//		System.out.println(getNameAndExpeOfLowestPaid);
//
//		EmployeeController emp5 = new EmployeeController();
//		List countOfEmployee = emp5.employeeCount();
//		System.out.println(countOfEmployee);
//
//		Employee employee1 = new Employee();
//		employee1.setProfile("test");
//		employee1.setSalary(25000d);
//		EmployeeController emp6 = new EmployeeController();
//		List employeeSalaryGTFromProfile = emp6.employeeSalaryGTFromProfile(employee1);
//		System.out.println(employeeSalaryGTFromProfile);
//
//		Employee employee2 = new Employee();
//		employee2.setName("radha");
//		employee2.setProfile("support");
//		EmployeeController emp7 = new EmployeeController();
//		String setEmpNameAndProfile = emp7.setEmpNameAndProfile(employee2);
//		System.out.println(setEmpNameAndProfile);
//
//		EmployeeController emp8 = new EmployeeController();
//		double secHighestSalary = emp8.secHighestSalary();
//		System.out.println(secHighestSalary);
//
//		EmployeeController emp9 = new EmployeeController();
//		double secLowestSalary = emp9.secLowestSalary();
//		System.out.println(secLowestSalary);
//
//		Employee employee3 = new Employee();
//		employee3.setProfile("dev");
//		EmployeeController emp10 = new EmployeeController();
//		double avgSalaryByDepartment = emp10.avgSalaryByDepartment(employee3);
//		System.out.println(avgSalaryByDepartment);
//
//		EmployeeController emp11 = new EmployeeController();
//		ArrayList lowestExperience = emp11.lowestExperirence();
//		System.out.println(lowestExperience);
//
//		EmployeeController emp12 = new EmployeeController();
//		String lowestAgeWithMaxSalary = emp12.lowestAgeWithMaxSalary();
//		System.out.println(lowestAgeWithMaxSalary);
		
		EmployeeController emp13 = new EmployeeController();
		String removeAll = emp13.removeAll();
		System.out.println(removeAll);

	}

}
