package com.btm.task_app.controller;

import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;

import com.btm.task_app.domain.dto.ErrorDto;

@ControllerAdvice
public class GlobalExceptionHandler {	
	
	public ResponseEntity<ErrorDto> handleValidationExceptions (MethodArgumentNotValidException ex){
		String errorMessage = ex.getBindingResult()
				.getFieldErrors()
				.stream()
				.findFirst()
				.map(DefaultMessageSourceResolvable::getDefaultMessage)
				.orElse("Validation Failed.");
		ErrorDto errorDto = new ErrorDto(errorMessage);
				return new ResponseEntity<>(errorDto, HttpStatus.BAD_REQUEST);
				
				
		}

}
