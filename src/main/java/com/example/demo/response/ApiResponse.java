package com.example.demo.response;



import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;


@Data
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApiResponse {
	
	
	public String message;
	public boolean status;
	public  Object data;
	
	

}
