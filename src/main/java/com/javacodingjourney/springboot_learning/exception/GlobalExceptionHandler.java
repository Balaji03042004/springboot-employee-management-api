package com.javacodingjourney.springboot_learning.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import jakarta.validation.ConstraintViolationException;


/*- @ControllerAdvice → Global exception handling across controllers.
  - @ExceptionHandler → Handles a specific exception type.
*/
@ControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<ErrorResponse> handleResourceNotFoundException(ResourceNotFoundException exception)
	{
		ErrorResponse errorResponse  =new ErrorResponse(HttpStatus.NOT_FOUND.value(),
	            exception.getMessage());
		
		return new ResponseEntity<>(
				errorResponse,
                HttpStatus.NOT_FOUND
        );
		
	}
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ErrorResponse> handleValidationException(MethodArgumentNotValidException exception) {

		String errorMessage = exception.getBindingResult().getFieldErrors().get(0).getDefaultMessage();

		ErrorResponse errorResponse = new ErrorResponse(HttpStatus.BAD_REQUEST.value(), errorMessage);

		return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
	}
	
	
	@ExceptionHandler(ConstraintViolationException.class)
	public ResponseEntity<ErrorResponse> handleConstraintViolationException(
	        ConstraintViolationException exception) {

	    String errorMessage = exception.getConstraintViolations()
	            .iterator()
	            .next()
	            .getMessage();

	    ErrorResponse errorResponse = new ErrorResponse(
	            HttpStatus.BAD_REQUEST.value(),
	            errorMessage
	    );

	    return new ResponseEntity<>(
	            errorResponse,
	            HttpStatus.BAD_REQUEST
	    );
	}
	
	@ExceptionHandler(IllegalArgumentException.class)
	public ResponseEntity<ErrorResponse> handleIllegalArgumentException(
	        IllegalArgumentException exception) {

	    ErrorResponse errorResponse = new ErrorResponse(
	            HttpStatus.BAD_REQUEST.value(),
	            exception.getMessage()
	    );

	    return new ResponseEntity<>(
	            errorResponse,
	            HttpStatus.BAD_REQUEST
	    );
	}
}
