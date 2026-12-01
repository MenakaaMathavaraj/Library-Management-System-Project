package com.lms.exception;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.lms.util.ApiError;

@ControllerAdvice
public class LibraryExceptionHandler {

	//create separate to handle exception and to set response
	@ExceptionHandler(BookNotFoundException.class)
	public ResponseEntity<Object> handleBookNotFoundException(BookNotFoundException exception){
		//message,httpstatus code,details,date&time
		ApiError error=new ApiError();
		error.setMessage(exception.getMessage());
		error.setStatus(HttpStatus.NOT_FOUND);
		error.setTimeStamp(LocalDateTime.now());
		List<String> details=new ArrayList<>();
		details.add("Book Not Found");
		error.setDetails(details);
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
	}
}
