package com.example.demo.entiry;

import java.sql.Date;

import org.antlr.v4.runtime.misc.NotNull;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;

@Entity

@Table(name = "emp")
public class Employee {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	public Integer empno;
	
	
	public String ename;
	
	public String jod;
	
	public Integer mgr;
	
	public Date  hiredate;
	
	public  Integer sal;
	
	public Integer comm  ;
	
	public Integer deptno;
	
	

}
