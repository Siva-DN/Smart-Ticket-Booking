package com.ShowBooking.TicketBookingSystem.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;

public class GlobalExceptionHandler {

	// handle seat already booked

	@ExceptionHandler(SeatAlreadyBookedException.class)
	public ResponseEntity<String> handleSeatBooked(SeatAlreadyBookedException ex) {
		return new ResponseEntity<>(ex.getMessage(), HttpStatus.BAD_REQUEST);
	}

	// Handle not found
	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<String> handleNotFound(ResourceNotFoundException ex) {
		return new ResponseEntity<>(ex.getMessage(), HttpStatus.NOT_FOUND);
	}

	// NEW: Handle Seat Not Found
	@ExceptionHandler(SeatNotFoundException.class)
	public ResponseEntity<String> handleSeatNotFound(SeatNotFoundException ex) {
		return new ResponseEntity<>(ex.getMessage(), HttpStatus.NOT_FOUND);
	}

	// NEW: Handle Event Not Found
	@ExceptionHandler(EventNotFoundException.class)
	public ResponseEntity<String> handleEventNotFound(EventNotFoundException ex) {
		return new ResponseEntity<>(ex.getMessage(), HttpStatus.NOT_FOUND);
	}

	// Handle General Exception
	@ExceptionHandler(Exception.class)
	public ResponseEntity<String> handleGeneral(Exception ex) {
		return new ResponseEntity<>("Something went wrong", HttpStatus.INTERNAL_SERVER_ERROR);
	}
}
