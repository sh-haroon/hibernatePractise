package com.entity;

import java.util.Set;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;

@Entity
public class Department {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int did;
	private String dname;

	@OneToMany(mappedBy = "department")
	Set<Student> students;

	public int getDid() {
		return did;
	}

	public String getDname() {
		return dname;
	}

	public Set<Student> getStudents() {
		return students;
	}

	public void setDid(int did) {
		this.did = did;
	}

	public void setDname(String dname) {
		this.dname = dname;
	}

	public void setStudents(Set<Student> students) {
		this.students = students;
	}
	
}
