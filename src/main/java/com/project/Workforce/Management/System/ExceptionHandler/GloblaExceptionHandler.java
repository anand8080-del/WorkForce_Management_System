package com.project.Workforce.Management.System.ExceptionHandler;

import java.time.ZonedDateTime;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.project.Workforce.Management.System.errorresponse.ErrorResponse;

import lombok.RequiredArgsConstructor;



@RestControllerAdvice
@RequiredArgsConstructor
public class GloblaExceptionHandler {
	
	private final ErrorResponse error;
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ErrorResponse> methodArgumentNotValidException(MethodArgumentNotValidException ex)
	{
		HttpHeaders header = new HttpHeaders();
		header.set("message", "Enter Valid Data");
		
		error.setMessage(ex.getBindingResult().getFieldErrors().get(0).getDefaultMessage());
		error.setTimestamp(ZonedDateTime.now());
		error.setTrace(ex.getStackTrace()[0].toString());
		
		  return new ResponseEntity<>(error, header, HttpStatus.BAD_REQUEST);
	}

	@ExceptionHandler(EmployeeIdNotFoundException.class)
	public ResponseEntity<ErrorResponse> EmployeeIdNotFoundException(EmployeeIdNotFoundException ex)
	{
		HttpHeaders header = new HttpHeaders();
		header.set("message", "Please Enter Valid Id ");
		
		error.setMessage(ex.getMessage());
		error.setTimestamp(ZonedDateTime.now());
		error.setTrace(ex.getStackTrace()[0].toString());
		
		return new ResponseEntity<ErrorResponse>(error, header, HttpStatus.BAD_REQUEST);
		
	}
	
	@ExceptionHandler(NullDataException.class)
	public ResponseEntity<ErrorResponse> EmployeeIdNotFoundException(NullDataException ex)
	{
		HttpHeaders header = new HttpHeaders();
		header.set("message", "No data Present Inside the DB ");
		
		error.setMessage(ex.getMessage());
		error.setTimestamp(ZonedDateTime.now());
		error.setTrace(ex.getStackTrace()[0].toString());
		
		return new ResponseEntity<ErrorResponse>(error, header, HttpStatus.NO_CONTENT);
		
	}
	
	// Duplicate Email Exception
    @ExceptionHandler(EmailAlreadyExistsException.class)
    public ResponseEntity<ErrorResponse> emailAlreadyExistsException(
            EmailAlreadyExistsException ex) {

        HttpHeaders header = new HttpHeaders();
        

        header.set("message", "Email Already Exists");

        error.setMessage(ex.getMessage());
        error.setTimestamp(ZonedDateTime.now());
        error.setTrace(ex.getStackTrace()[0].toString());

        return new ResponseEntity<>(
                error, header, HttpStatus.CONFLICT);
    }
    
    //Some Exception handling Remaining Handle After Some Time 

}
