package com.ShowBooking.TicketBookingSystem.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.ShowBooking.TicketBookingSystem.model.Events;
import com.ShowBooking.TicketBookingSystem.repository.EventsRepository;

@Service
public class EventService {

	@Autowired
	EventsRepository eventRepo;

	 public Page<Events> getAllEvents(int page, int size) {

	        Pageable pageable = PageRequest.of(
	                page,
	                size,
	                Sort.by("date").descending()
	        );

	        return eventRepo.findAll(pageable);
	    }

}
