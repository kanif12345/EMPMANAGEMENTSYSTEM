package com.example.demo.repo;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.demo.entiry.Employee;
import com.example.demo.enums.JobRole;
@Repository
public interface empRepo extends JpaRepository<Employee, Integer> {
	
	public Optional<Employee>  getByEmaild(String emailId);
	
	
	@Query("SELECT e from Employee e Where e.Jobrole = :Jobrole")
	public List<Employee> getByjobrole(@Param ("Jobrole") JobRole Jobrole);
	
	

}
