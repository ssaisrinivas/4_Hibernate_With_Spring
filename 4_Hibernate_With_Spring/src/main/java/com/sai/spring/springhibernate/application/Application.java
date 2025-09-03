package com.sai.spring.springhibernate.application;

import java.sql.SQLException;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.sai.spring.springhibernate.business.EmployeeBusinessImpl;
import com.sai.spring.springhibernate.entities.Employee;

public class Application {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {

		ApplicationContext context = new ClassPathXmlApplicationContext("configmetadata.xml");

		EmployeeBusinessImpl employeeBusinessImpl = (EmployeeBusinessImpl) context.getBean("employeeBusinessImpl");
		
		Employee employee = new Employee(1009, "Lakshmfi", "9704567213", "America" , 7);
		
		employeeBusinessImpl.save(employee);
		
		employeeBusinessImpl.update( new Employee(1005, "Mani", "432187654", "Mumbai" , 5));
		employeeBusinessImpl.delete( new Employee(1004, "Srinivas", "432187654", "USA" , 9));
		System.out.println(employeeBusinessImpl.findAll());
		System.out.println();
		System.out.println(employeeBusinessImpl.findById(1005));
		
		
	}

}
