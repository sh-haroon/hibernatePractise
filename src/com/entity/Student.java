package com.entity;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
@Entity
public class Student {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int sid;
	private String sname;
	private String location;
	private int age;
	
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "did")
	Department department;

	public int getSid() {
		return sid;
	}

	public String getSname() {
		return sname;
	}

	public String getLocation() {
		return location;
	}

	public int getAge() {
		return age;
	}

	public Department getDepartment() {
		return department;
	}

	public void setSid(int sid) {
		this.sid = sid;
	}

	public void setSname(String sname) {
		this.sname = sname;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public void setDepartment(Department department) {
		this.department = department;
	}
}
