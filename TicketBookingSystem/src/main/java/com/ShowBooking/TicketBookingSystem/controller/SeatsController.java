package com.ShowBooking.TicketBookingSystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ShowBooking.TicketBookingSystem.model.Seats;
import com.ShowBooking.TicketBookingSystem.service.SeatService;

@RestController
public class SeatsController {

	@Autowired
	private SeatService seatService;

	@GetMapping("/available")
	public List<Seats> getAvailableSeats(@RequestParam Long eventId) {
		return seatService.getAvaliableSeats(eventId);
	}



}
