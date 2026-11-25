package com.project.Workforce.Management.System.ExceptionHandler;

public class EmailAlreadyExistsException extends RuntimeException{
	
	public EmailAlreadyExistsException(String message)
	{
		super(message);
	}

}
