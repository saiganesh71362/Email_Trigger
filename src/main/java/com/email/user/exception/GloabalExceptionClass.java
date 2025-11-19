package com.email.user.exception;

import java.rmi.StubNotFoundException;
import java.util.Date;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

@ControllerAdvice
public class GloabalExceptionClass {

	@ExceptionHandler(StubNotFoundException.class)
	public ResponseEntity<ExceptionMessage> handleStudentNotFoundException(StubNotFoundException stubNotFoundException,
			WebRequest webRequest) {

		ExceptionMessage exception = new ExceptionMessage(new Date(), stubNotFoundException.getMessage(),
				webRequest.getDescription(false));

		return new ResponseEntity<ExceptionMessage>(exception, HttpStatus.NOT_FOUND);
	}

	@ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleGeneralError(Exception ex) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Something went wrong: " + ex.getMessage());
    }
}
