package com.example.rewards.exception;

/**
 * Exception thrown when a requested resource cannot be found.
 */
public class ResourceNotFoundException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	/**
	 * Creates a resource not found exception.
	 *
	 * @param message error message
	 */
	public ResourceNotFoundException(String message) {
		super(message);
	}
}