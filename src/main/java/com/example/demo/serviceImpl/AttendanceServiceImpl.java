package com.example.demo.serviceImpl;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entiry.Attendance;
import com.example.demo.repo.attendanceRepo;
import com.example.demo.repo.empRepo;
import com.example.demo.service.attendanceService;

@Service
public class AttendanceServiceImpl implements attendanceService  {
	
	
	

	@Autowired
	private attendanceRepo attendanceRepo;
	
	@Autowired
	private empRepo empRepo;
	
//
//	@Override
//	public Attendance save(Attendance attendance) {
//		
//	     
//		return null;
//	}


	@Override
	public Attendance save(String email, LocalDateTime loginTime, LocalDateTime logoutTime) {
		// TODO Auto-generated method stub
		return null;
	}
	
	
	
	
	
	

}
