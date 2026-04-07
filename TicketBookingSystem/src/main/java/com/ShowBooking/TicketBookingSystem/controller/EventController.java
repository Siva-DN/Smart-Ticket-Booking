package com.ShowBooking.TicketBookingSystem.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ShowBooking.TicketBookingSystem.model.Events;
import com.ShowBooking.TicketBookingSystem.service.EventService;

@RestController
@RequestMapping("/events")
public class EventController {


	@Autowired
	private EventService service;


	@GetMapping
	public Page<Events> getEvents(@RequestParam int page,@RequestParam int size){

		return service.getAllEvents(page, size);
	}


}
