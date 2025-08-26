package com.sai.spring.springhibernate.entities;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="employee")
public class Employee  {

	@Id
	private int id;
	
	@Column(name="ename")
	private String ename;
	
	private String contact;
	
	private String address;
	
	private int experiance;
	
		
	public Employee() {
		super();
	}
	
	public Employee(int id, String ename, String contact, String address, int experiance) {
		super();
		this.id = id;
		this.ename = ename;
		this.contact = contact;
		this.address = address;
		this.experiance = experiance;
	}
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getEname() {
		return ename;
	}
	public void setEname(String ename) {
		this.ename = ename;
	}
	public String getContact() {
		return contact;
	}
	public void setContact(String contact) {
		this.contact = contact;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public int getExperiance() {
		return experiance;
	}
	public void setExperiance(int experiance) {
		this.experiance = experiance;
	}
	
	@Override
	public String toString() {
		return "Employee [id=" + id + ", ename=" + ename + ", contact=" + contact + ", address=" + address
				+ ", experiance=" + experiance + "]";
	}
	
	
	
	
	
}
