package br.com.asclepio.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import br.com.asclepio.auth.payload.ApiResponse;

@RestControllerAdvice
public class RestExceptionHandler {
	
	@ExceptionHandler(value = {ResourceNotFoundException.class})
	public ResponseEntity resourceNotFound(ResourceNotFoundException  ex, WebRequest request) {
        return new ResponseEntity<String>(HttpStatus.BAD_REQUEST);
	}
	
	@ExceptionHandler(value = {InvalidEntityException.class})
	public ApiResponse resourceNotFound(InvalidEntityException  ex, WebRequest request) {
		return ApiResponse.erro(ex.getMessage());
	}
	
	@ExceptionHandler(value = {AppException.class})
	public ApiResponse invalidRequest(AppException  ex, WebRequest request) {
		return ApiResponse.erro(ex.getMessage());
	}

}
