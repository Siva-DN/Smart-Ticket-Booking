package com.ShowBooking.TicketBookingSystem.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ShowBooking.TicketBookingSystem.model.Seats;

@Repository
public interface SeatsRepository extends JpaRepository<Seats, Long> {

    List<Seats> findByEvent_EventId(Long eventId);

    List<Seats> findByEvent_EventIdAndBookedFalse(Long eventId);
}