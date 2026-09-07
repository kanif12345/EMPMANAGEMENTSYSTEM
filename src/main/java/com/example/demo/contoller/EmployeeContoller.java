package com.example.demo.contoller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.demo.configuration.JwtHelper;
import com.example.demo.entiry.Employee;
import com.example.demo.enums.JobRole;
import com.example.demo.response.ApiResponse;
import com.example.demo.serviceImpl.EmployeeServiceImpl;

@RestController
@RequestMapping("/employee")
public class EmployeeContoller {

    private final JwtHelper jwtHelper;
	
	private EmployeeServiceImpl employeeServiceImpl;

	public EmployeeContoller(EmployeeServiceImpl employeeServiceImpl, JwtHelper jwtHelper)
	{
		this.employeeServiceImpl=employeeServiceImpl;
		this.jwtHelper = jwtHelper;
	}
	
	  @PostMapping("/save")
	    public ResponseEntity<ApiResponse> saveEmployee(@RequestBody Employee employee) {

	        ApiResponse response = employeeServiceImpl.saveEmp(employee);

	        return new ResponseEntity<>(response, HttpStatus.ACCEPTED);
	        
	    }
	  
	  @GetMapping("/getEmp")
	  public ResponseEntity<ApiResponse> getAllEmployee() {

	      List<Employee> emp = employeeServiceImpl.getAllEmployee();

	      ApiResponse response = ApiResponse.builder()
	              .status(true)
	              .message("Employee list fetched successfully")
	              .data(emp)
	              .build();

	      return new ResponseEntity<>(response, HttpStatus.OK);
	  }
	  
	  
	  @GetMapping("/getEmpById/{id}")
	  public ResponseEntity<ApiResponse> getById(@PathVariable Integer id)
	  {
		  
		   ApiResponse response= employeeServiceImpl.getById(id);
		  
		  return new ResponseEntity<>(response, HttpStatus.OK);
	  }
	  
	  @DeleteMapping("/deleteById/{id}")
	  public ResponseEntity<ApiResponse> deletedById(@PathVariable Integer id)
	  {
		   ApiResponse response= employeeServiceImpl.daleteById(id);
		 
		  return new ResponseEntity<>(response, HttpStatus.OK); 
				  
	  }
	  
	  @GetMapping("/getByEmialId/{EmailId}")
	  public ResponseEntity<ApiResponse> FindByEmailId(@PathVariable String EmailId) {
		  
		  ApiResponse response = employeeServiceImpl.getByEmailId(EmailId);
		  return new ResponseEntity<>(response, HttpStatus.OK);
		  
	}
	  
	  @GetMapping("/getByRole/{role}")
	  public ResponseEntity<List<Employee>> findByRole(@PathVariable String role) 
	  {
		  List<Employee> byRole = employeeServiceImpl.getByRole(role);
		  return new ResponseEntity<>(byRole,HttpStatus.OK);
		  
	  }
	  
	  
	  
	  @PostMapping("/login")
	  public ResponseEntity<ApiResponse> login(@RequestBody Employee employee)
	  {
	        ApiResponse login = employeeServiceImpl.login(employee);
	        
	     return new ResponseEntity<>(login,login.isStatus() ?  HttpStatus.OK : HttpStatus.UNAUTHORIZED);
	  }
	  
}
