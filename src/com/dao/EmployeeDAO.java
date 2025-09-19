package com.dao;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;

import com.configuration.HBConfiguration;
import com.entity.Employee;

public class EmployeeDAO {
	private SessionFactory factory = HBConfiguration.setConfiguration();

	public boolean insertValues(Employee employee) {
		Session session = factory.openSession();
		session.save(employee);
		session.beginTransaction().commit();
		session.close();
		return true;

	}

	public List totalExpenses() {
		Session session = factory.openSession();
		Criteria criteria = session.createCriteria(Employee.class);
		criteria.setProjection(Projections.sum("salary"));
//		session.close();
		return criteria.list();

	}

	public List maxSalaryFromProfile(Employee employee) {
		Session session = factory.openSession();
		Criteria criteria = session.createCriteria(Employee.class);
		criteria.setProjection(Projections.max("salary"));
		criteria.add(Restrictions.eq("profile", employee.getProfile()));
//		session.close();
		return criteria.list();
	}

	public List avgExperience() {
		Session session = factory.openSession();
		Criteria criteria = session.createCriteria(Employee.class);
		criteria.setProjection(Projections.avg("experience"));
//		session.close();
		return criteria.list();

	}

	public List getNameOfHighestPaid() {
		Session session = factory.openSession();
		Criteria criteria = session.createCriteria(Employee.class);
		criteria.addOrder(Order.desc("salary"));
		criteria.setMaxResults(2);
//		session.close();
		return criteria.list();
	}

	public List getNameAndExpeOfLowestPaid() {
		Session session = factory.openSession();
		Criteria criteria = session.createCriteria(Employee.class);
		criteria.addOrder(Order.asc("salary"));
		criteria.setMaxResults(1);
//		session.close();
		return criteria.list();
	}

	public List employeeCount() {
		Session session = factory.openSession();
		Criteria criteria = session.createCriteria(Employee.class);
		criteria.setProjection(Projections.count("id"));
		List id = criteria.list();
//		session.close();
		return id;

	}

	public List employeeSalaryGTFromProfile(Employee employee1) {
		Session session = factory.openSession();
		Criteria criteria = session.createCriteria(Employee.class);
		criteria.add(Restrictions.eq("profile", employee1.getProfile()));
		criteria.add(Restrictions.gt("salary", employee1.getSalary()));
//		session.close();
		return criteria.list();
	}

	public List setEmpNameAndProfile(Employee employee2) {
		Session session = factory.openSession();
		Criteria criteria = session.createCriteria(Employee.class);
		criteria.add(Restrictions.eq("name", employee2.getName()));
		List<Employee> list = criteria.list();
//		session.close();
		return list;

	}

	public boolean updateValue(Employee employee3) {
		Session session = factory.openSession();
		Criteria criteria = session.createCriteria(Employee.class);
		session.update(employee3);
		session.beginTransaction().commit();
//		session.close();
		return true;
	}

	public List secHighestSalary() {
		Session session = factory.openSession();
		Criteria criteria = session.createCriteria(Employee.class);
		criteria.addOrder(Order.desc("salary"));
		criteria.setMaxResults(1);
		List<Employee> list = criteria.list();
//		session.close();
		return list;

	}

	public List secMaxValue(double maxSalary) {
		Session session = factory.openSession();
		Criteria criteria = session.createCriteria(Employee.class);
		criteria.add(Restrictions.lt("salary", maxSalary));
		List<Employee> list2 = criteria.list();
//		session.close();
		return list2;
	}

	public List secLowestSalary() {
		Session session = factory.openSession();
		Criteria criteria = session.createCriteria(Employee.class);
		criteria.addOrder(Order.asc("salary"));
		criteria.setMaxResults(1);
		List<Employee> list = criteria.list();
//		session.close();
		return list;

	}

	public List secMinValue(double minSalary) {
		Session session = factory.openSession();
		Criteria criteria = session.createCriteria(Employee.class);
		criteria.add(Restrictions.gt("salary", minSalary));
		criteria.setMaxResults(1);
		List<Employee> list2 = criteria.list();
//		session.close();
		return list2;
	}

	public List<Double> avgSalaryByDepartment(Employee employee3) {
		Session session = factory.openSession();
		Criteria criteria = session.createCriteria(Employee.class);
		criteria.add(Restrictions.eq("profile", "dev"));
		criteria.setProjection(Projections.avg("salary"));
		List<Double> salary = criteria.list();
//		session.close();
		return salary;
	}

	public List lowestExperience() {
		Session session = factory.openSession();
		Criteria criteria = session.createCriteria(Employee.class);
		criteria.addOrder(Order.asc("experience"));
		criteria.setMaxResults(1);
		List<Employee> list = criteria.list();
//		session.close();
		return list;
	}

	public List lowestAgeWithMaxSalary() {
		Session session = factory.openSession();
		Criteria criteria = session.createCriteria(Employee.class);
		criteria.addOrder(Order.asc("age"));
		criteria.addOrder(Order.desc("salary"));
		criteria.setMaxResults(1);
		List<Employee> list = criteria.list();
//		session.close();
		return list;
	}

	public List removeAll() {
		Session session = factory.openSession();
		Criteria criteria = session.createCriteria(Employee.class);
		List<Employee> list = criteria.list();
//		session.close();
		return list;
	}

	public boolean delete(Employee employee2) {
		Session session = factory.openSession();
		Criteria criteria = session.createCriteria(Employee.class);
		session.delete(employee2);
		session.beginTransaction().commit();
//		session.close();
		return true;
	}

}
