package com.ShowBooking.TicketBookingSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ShowBooking.TicketBookingSystem.model.Events;

@Repository
public interface EventsRepository extends JpaRepository<Events,Long> {

}
