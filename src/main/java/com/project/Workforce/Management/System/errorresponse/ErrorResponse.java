package com.project.Workforce.Management.System.errorresponse;

import java.time.ZonedDateTime;

import org.springframework.stereotype.Component;

@Component
public class ErrorResponse {

	
	String message;
	String trace;
	ZonedDateTime timestamp;
	
	
	
	
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public String getTrace() {
		return trace;
	}
	public void setTrace(String trace) {
		this.trace = trace;
	}
	public ZonedDateTime getTimestamp() {
		return timestamp;
	}
	public void setTimestamp(ZonedDateTime timestamp) {
		this.timestamp = timestamp;
	}
	
	
	
	
}
