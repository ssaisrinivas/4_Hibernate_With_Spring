package com.sai.spring.springhibernate.business;

import java.util.List;

import com.sai.spring.springhibernate.entities.Employee;

public interface EmployeeBusiness {

	public void save(Employee employee) ;

	public void update(Employee employee);

	public void delete(Employee employee);
	
	public Employee findById(int id);

	public List<Employee> findAll() ;
	
}
