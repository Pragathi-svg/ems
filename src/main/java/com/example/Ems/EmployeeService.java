package com.example.Ems;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service

public class EmployeeService {
	
	@Autowired
    private EmployeeInterface repository;
    public EmployeeService (EmployeeInterface repository)
    {
    	this .repository = repository;
    }
	
	public List<Employee> getAllEmployees()
	{
		return repository.findAll ();
	}
	public Employee getEmployeebyid (Long id)
	{
		return repository .findById(id) .orElse (null);
		
	}	
	
	public  Employee saveEmployee  (Employee employee)
	{
		return repository.save(employee);
	}
    public void deleteEmployee (Long id)
    {
    	repository. deleteById(id);
    }
}

