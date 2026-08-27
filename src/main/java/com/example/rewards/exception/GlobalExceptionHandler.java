package com.example.rewards.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * Handles exceptions thrown by REST controllers.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

	/**
	 * Handles requests for resources that do not exist.
	 *
	 * @param exception resource not found exception
	 * @return HTTP 404 response
	 */
	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<ErrorResponse> handleResourceNotFound(ResourceNotFoundException exception) {

		ErrorResponse response = new ErrorResponse(LocalDateTime.now(), HttpStatus.NOT_FOUND.value(), "Not Found",
				exception.getMessage());

		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
	}

	/**
	 * Handles invalid argument exceptions.
	 *
	 * @param exception illegal argument exception
	 * @return HTTP 400 response
	 */
	@ExceptionHandler(IllegalArgumentException.class)
	public ResponseEntity<ErrorResponse> handleIllegalArgument(IllegalArgumentException exception) {

		ErrorResponse response = new ErrorResponse(LocalDateTime.now(), HttpStatus.BAD_REQUEST.value(), "Bad Request",
				exception.getMessage());

		return ResponseEntity.badRequest().body(response);
	}

	/**
	 * Represents an API error response.
	 */
	public static class ErrorResponse {

		private LocalDateTime timestamp;
		private int status;
		private String error;
		private String message;

		/**
		 * Creates an error response.
		 *
		 * @param timestamp error timestamp
		 * @param status    HTTP status
		 * @param error     HTTP error
		 * @param message   error message
		 */
		public ErrorResponse(LocalDateTime timestamp, int status, String error, String message) {
			this.timestamp = timestamp;
			this.status = status;
			this.error = error;
			this.message = message;
		}

		public LocalDateTime getTimestamp() {
			return timestamp;
		}

		public int getStatus() {
			return status;
		}

		public String getError() {
			return error;
		}

		public String getMessage() {
			return message;
		}
	}
}