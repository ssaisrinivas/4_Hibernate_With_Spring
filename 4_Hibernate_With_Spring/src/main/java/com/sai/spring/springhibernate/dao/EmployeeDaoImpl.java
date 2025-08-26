package com.sai.spring.springhibernate.dao;

import java.util.List;

import org.springframework.transaction.annotation.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.orm.hibernate5.HibernateTemplate;
import com.sai.spring.springhibernate.entities.Employee;



@Component("employeeDaoImpl")
public class EmployeeDaoImpl implements EmployeeDao {

	@Autowired
	private HibernateTemplate hibernateTemplate;

	@Transactional(readOnly = false)
	@Override
	public void save(Employee employee) {
		hibernateTemplate.save(employee);
	}

	@Override
	@Transactional(readOnly = false)
	public void update(Employee employee) {
		hibernateTemplate.update(employee);
	}

	@Override
	@Transactional(readOnly = false)
	public void delete(Employee employee) {
		hibernateTemplate.delete(employee);
	}

	@Override
	@Transactional(readOnly = false)
	public Employee findById(int id) {
		return hibernateTemplate.get(Employee.class, id);
	}

	@Override
	@Transactional(readOnly = false)
	public List<Employee> findAll() {
		return hibernateTemplate.loadAll(Employee.class);
	}

}
