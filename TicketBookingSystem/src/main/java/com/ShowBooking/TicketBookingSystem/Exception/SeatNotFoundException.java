package com.ShowBooking.TicketBookingSystem.Exception;

public class SeatNotFoundException extends RuntimeException {

	public SeatNotFoundException(String message) {
		super(message);
	}
}
