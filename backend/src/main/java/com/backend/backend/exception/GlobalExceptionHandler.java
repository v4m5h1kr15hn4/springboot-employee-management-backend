package com.backend.backend.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.backend.backend.responseStructure.ResponseStructure;

public class GlobalExceptionHandler {

	
	@ExceptionHandler(IdValidationException.class)
	public ResponseEntity<ResponseStructure<String>> IdValidationExceptionHandler(IdValidationException id){
		
		ResponseStructure<String> rs = new ResponseStructure<>();
		rs.setStatusCode(HttpStatus.BAD_REQUEST.value());
		rs.setMessage(""+id.getMessage());
		rs.setData(null);
		
		return new ResponseEntity<ResponseStructure<String>>(rs, HttpStatus.BAD_REQUEST);
	}

}
