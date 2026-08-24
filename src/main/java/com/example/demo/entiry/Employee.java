package com.example.demo.entiry;

import java.sql.Date;

import com.example.demo.enums.JobRole;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "emp")
public class Employee {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "emp_id")
	private Integer empno;
	
	public String ename;
	
	@Enumerated(EnumType.STRING)
	public JobRole Jobrole;
	
	public Integer mgr;
	
	public Date  hiredate;
	
	public  Integer sal;
	
	public Integer comm  ;
	
	public Integer deptno;
	
	public String emaild;
	
	public String password;
	
	

}
