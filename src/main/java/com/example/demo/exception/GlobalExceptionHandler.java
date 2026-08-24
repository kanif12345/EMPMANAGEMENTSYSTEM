package com.example.demo.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.example.demo.response.ApiResponse;



@RestControllerAdvice
public class GlobalExceptionHandler {
	
	
	@ExceptionHandler(NotFoundException.class)
	public ResponseEntity<ApiResponse> NotFoundExceptionHandler(NotFoundException ex)
	{
		String message = ex.getMessage();
		
		ApiResponse response = new ApiResponse(message,false,null);
		return new ResponseEntity<ApiResponse>(response, HttpStatus.OK);
		
	}
	
	
	
	
}



