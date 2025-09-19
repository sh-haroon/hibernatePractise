package com.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class Employee {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int id;
	private String name;
	private String profile;
	private String email;
	private double salary;
	private int age;
	private int experience;

	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public String getProfile() {
		return profile;
	}

	public String getEmail() {
		return email;
	}

	public double getSalary() {
		return salary;
	}

	public int getAge() {
		return age;
	}

	public int getExperience() {
		return experience;
	}

	public void setId(int id) {
		this.id = id;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setProfile(String profile) {
		this.profile = profile;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public void setExperience(int experience) {
		this.experience = experience;
	}

	@Column(name = "branch_location")
	private String branchLocation;

	public String getBranchLocation() {
		return branchLocation;
	}

	public void setBranchLocation(String branchLocation) {
		this.branchLocation = branchLocation;
	}

	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", profile=" + profile + ", email=" + email + ", salary="
				+ salary + ", age=" + age + ", experience=" + experience + ", branchLocation=" + branchLocation + "]";
	}

}
