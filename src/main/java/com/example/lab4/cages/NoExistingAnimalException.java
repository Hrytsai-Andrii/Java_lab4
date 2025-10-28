package com.example.lab4.cages;

public class NoExistingAnimalException extends RuntimeException {
	private static final long serialVersionUID = 1L;

	public NoExistingAnimalException() {}

	public NoExistingAnimalException(String message) {
		super(message);
	}

	public NoExistingAnimalException(Throwable cause) {
		super(cause);
	}

	public NoExistingAnimalException(String message, Throwable cause) {
		super(message, cause);
	}

	public NoExistingAnimalException(String message, Throwable cause, boolean enableSuppression,
			boolean writableStackTrace) {
		super(message, cause, enableSuppression, writableStackTrace);
	}

}
