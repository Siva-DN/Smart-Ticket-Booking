package com.ShowBooking.TicketBookingSystem.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ShowBooking.TicketBookingSystem.Exception.EventNotFoundException;
import com.ShowBooking.TicketBookingSystem.Exception.ResourceNotFoundException;
import com.ShowBooking.TicketBookingSystem.Exception.SeatAlreadyBookedException;
import com.ShowBooking.TicketBookingSystem.Exception.SeatNotFoundException;
import com.ShowBooking.TicketBookingSystem.model.Booking;
import com.ShowBooking.TicketBookingSystem.model.Events;
import com.ShowBooking.TicketBookingSystem.model.Seats;
import com.ShowBooking.TicketBookingSystem.model.user;
import com.ShowBooking.TicketBookingSystem.repository.BookingRepository;
import com.ShowBooking.TicketBookingSystem.repository.EventsRepository;
import com.ShowBooking.TicketBookingSystem.repository.SeatsRepository;
import com.ShowBooking.TicketBookingSystem.repository.UserRepository;

@Service
public class BookingService {

	@Autowired
    private BookingRepository bookingRepo;

	 @Autowired
	    private SeatsRepository seatRepo;

	    @Autowired
	    private UserRepository userRepo;

	    @Autowired
	    private EventsRepository eventRepo;


	    public Booking bookSeat(Long userId, Long eventId, Long seatId) {

	    	//1.Get seat
	    	Seats seat = seatRepo.findById(seatId).orElseThrow(() ->new SeatNotFoundException("Seat not found"));


	    	//2.Check already booked
	    	if(Seats.isBooked()) {
	    		throw new SeatAlreadyBookedException("Seat already booked!!!");
	    	}

	    	//3.Get user & event
	    	user user =userRepo.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User not found"));

	    	 Events event = eventRepo.findById(eventId)
	                 .orElseThrow(() -> new EventNotFoundException("Event not found"));

	         // 4. Mark seat booked

	    	 seat.setBooked(true);
	    	 seatRepo.save(seat);

	    	 //5.create booking

	    	 Booking booking =new Booking();
	    	 booking.setUser(user);
	    	 booking.setEvent(event);
	    	 booking.setSeat(seat);
//	    	 booking.setBookingTime(LocalDateTime.now());

	    	 return bookingRepo.save(booking);
	    }

}
