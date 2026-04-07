package com.ShowBooking.TicketBookingSystem.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ShowBooking.TicketBookingSystem.model.Seats;
import com.ShowBooking.TicketBookingSystem.repository.SeatsRepository;

@Service
public class SeatService {

	@Autowired
	private SeatsRepository seatRepo;

	// Get only avali-able seats
	public List<Seats> getSeatsByEvent(Long eventId) {
		return seatRepo.findByEvent_EventId(eventId);
	}

	public List<Seats> getAvaliableSeats(Long EventId) {
		return seatRepo.findByEvent_EventIdAndBookedFalse(EventId);
	}

}
