package com.ShowBooking.TicketBookingSystem.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ShowBooking.TicketBookingSystem.model.Booking;
import com.ShowBooking.TicketBookingSystem.service.BookingService;

@RestController
@RequestMapping("/bookings")
public class BookingController {

	@Autowired
	private BookingService service;

	@PostMapping
	public Booking bookSeat(@RequestParam Long userId, @RequestParam Long eventId, @RequestParam Long seatId) {

		return service.bookSeat(userId, eventId, seatId);
	}

}
