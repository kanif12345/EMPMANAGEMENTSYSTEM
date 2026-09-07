package com.example.demo.serviceImpl;

import java.util.List;
import java.util.Optional;

import java.util.Arrays;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsPasswordService;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.demo.entiry.Employee;
import com.example.demo.enums.JobRole;
import com.example.demo.exception.NotFoundException;
import com.example.demo.repo.empRepo;
import com.example.demo.response.ApiResponse;
import com.example.demo.service.empService;

@Service
public class EmployeeServiceImpl implements empService, UserDetailsService, UserDetailsPasswordService {

	      
	    @Autowired
	    private empRepo empRepo;
	    
	    
	@Override
	public ApiResponse saveEmp(Employee employee) {
		
		Optional<Employee> FindByEmailId= empRepo.getByEmaild(employee.emaild);
		
		if(FindByEmailId.isPresent())
		{
			throw new NotFoundException("Employee with email " + employee.emaild + " already exists");
		}
		
	    Employee  saveData=	empRepo.save(employee);
	   
	
		return ApiResponse.builder().message("Employee saved").status(true).build();
	}

	@Override
	public List<Employee> getAllEmployee() {
	
		
		return empRepo.findAll();
	}

	@Override
	public ApiResponse getById(Integer id) {
		
       Optional<Employee>   getById = 		empRepo.findById(id);
          if(getById.isPresent())
          {
        	  
        	  return ApiResponse.builder().message("Data found").status(true).data(getById).build();
          }
		
          return ApiResponse.builder().message("Data not found").status(false).build();
	}

	@Override
	public ApiResponse updateById(Integer id, Employee employee) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public ApiResponse daleteById(Integer id) {
		
		  Optional<Employee>   getById = empRepo.findById(id);
          if(getById.isPresent())
          {
        	  empRepo.deleteById(id);
        	  return ApiResponse.builder().message("Data Deleted seccefully").status(true).build();
        	  
          }
		// TODO Auto-generated method stub
          return ApiResponse.builder().message("Data not found").status(true).build();
	}


	public ApiResponse getByEmailId(String emailId) {
		
		Optional<Employee> getById= empRepo.getByEmaild(emailId);
		
		if(getById.isPresent())
		{
		   Optional<Employee> emp=	empRepo.getByEmaild(emailId);
		   
		   return ApiResponse.builder().message("Data Found").status(true).data(emp).build();
		}
		else
		{
			throw new NotFoundException("Employee with email " + emailId + " not Found");
		}
	}

	   @Override
	    public UserDetails loadUserByUsername(String emailId)
	            throws UsernameNotFoundException {

	        Employee employee = empRepo.getByEmaild(emailId)
	                .orElseThrow(() ->
	                    new UsernameNotFoundException(
	                        "Employee not found: " + emailId
	                    ));

	        return org.springframework.security.core.userdetails.User
	                .withUsername(employee.getEmaild())
	                .password(employee.getPassword())
	                .authorities("ROLE_EMPLOYEE")
	                .build();
	    }

	   @Override
	   public UserDetails updatePassword(UserDetails user, @Nullable String newPassword) {
		// TODO Auto-generated method stub
		return null;
	   }

	   @Override
	   public List<Employee> getByRole(String role) {

	       JobRole jobRole = Arrays.stream(JobRole.values())
	               .filter(r -> r.name().equalsIgnoreCase(role.trim()))
	               .findFirst()
	               .orElseThrow(() -> new NotFoundException("Role not found: " + role));

	       List<Employee> data = empRepo.getByjobrole(jobRole);

	       if (data.isEmpty()) {
	           throw new NotFoundException("No employees found for role: " + role);
	       }

	       return data;
	   }

	   @Override
	   public ApiResponse login(Employee employee) {
		
		   Optional<Employee> byEmaild = empRepo.getByEmaild(employee.emaild);
		   
		   
		 
		   
		   
		  if(byEmaild.isPresent())
			  
		  {
			  Employee employee2 = byEmaild.get();
			  if(employee.getPassword().equals(employee2.getPassword()))
			  {
				  return ApiResponse.builder().status(true).message("Emp login done").build();
			  }
			  
			  throw new NotFoundException("Invalid password: " );
			 
		  }
		  else
		  {
			  return ApiResponse.builder().status(false).message("Invalid Emaild").build();
		  }
		  
		
	   }

	   }
