package com.example.demo.service;

import java.time.LocalDateTime;

import com.example.demo.entiry.Attendance;

public interface attendanceService {
	
	public Attendance save(String email, LocalDateTime loginTime, LocalDateTime logoutTime);
	
	

}
