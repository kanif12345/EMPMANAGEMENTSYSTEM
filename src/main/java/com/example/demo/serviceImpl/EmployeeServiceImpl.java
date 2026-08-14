package com.example.demo.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entiry.Employee;
import com.example.demo.repo.empRepo;
import com.example.demo.response.ApiResponse;
import com.example.demo.service.empService;

@Service
public class EmployeeServiceImpl implements empService {

	      
	    @Autowired
	    private empRepo empRepo;
	    
	    
	@Override
	public ApiResponse saveEmp(Employee employee) {
		
	    Employee  saveData=	empRepo.save(employee);
	    
		
	
		return ApiResponse.builder().message("Employee saved").status(true).build();
	}

	@Override
	public List<Employee> getAllEmployee() {
	
		
		return empRepo.findAll();
	}

	@Override
	public ApiResponse getById(Integer id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public ApiResponse updateById(Integer id, Employee employee) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public ApiResponse daleteById(Integer id) {
		// TODO Auto-generated method stub
		return null;
	}

}
