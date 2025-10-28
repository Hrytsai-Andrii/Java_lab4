package com.example.lab4.cages;

public class AllPlaceOccupiedException extends RuntimeException {
	private static final long serialVersionUID = 1L;

	public AllPlaceOccupiedException() {
	}

	public AllPlaceOccupiedException(String message) {
		super(message);
	}

	public AllPlaceOccupiedException(Throwable cause) {
		super(cause);
	}

	public AllPlaceOccupiedException(String message, Throwable cause) {
		super(message, cause);
	}

	public AllPlaceOccupiedException(String message, Throwable cause, boolean enableSuppression,
			boolean writableStackTrace) {
		super(message, cause, enableSuppression, writableStackTrace);
	}

}
