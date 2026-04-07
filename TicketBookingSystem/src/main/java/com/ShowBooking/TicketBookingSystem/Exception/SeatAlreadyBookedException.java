package com.ShowBooking.TicketBookingSystem.Exception;

public class SeatAlreadyBookedException extends RuntimeException {


	public SeatAlreadyBookedException(String message) {
		super(message);
	}
}
