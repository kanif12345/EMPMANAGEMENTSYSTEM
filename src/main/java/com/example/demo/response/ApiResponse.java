package com.example.demo.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ApiResponse {
	
	
	public String message;
	public boolean status;
	public  Object data;
	
	

}
