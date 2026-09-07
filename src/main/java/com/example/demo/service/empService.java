package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import com.example.demo.entiry.Employee;
import com.example.demo.enums.JobRole;
import com.example.demo.response.ApiResponse;

public interface empService {
	
	
	
	public ApiResponse saveEmp(Employee employee);
	
	public  List<Employee> getAllEmployee();
	
	public ApiResponse getById(Integer id);
	
	public ApiResponse updateById(Integer id,Employee employee);
	
	public ApiResponse daleteById(Integer id);
	
	public ApiResponse getByEmailId(String emailId);
	
	public List<Employee> getByRole(String role);
	
	public ApiResponse login(Employee employee);

	
	
	
	
	

}
