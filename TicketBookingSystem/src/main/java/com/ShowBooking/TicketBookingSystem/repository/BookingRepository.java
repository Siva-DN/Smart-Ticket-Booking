package com.ShowBooking.TicketBookingSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ShowBooking.TicketBookingSystem.model.Booking;

@Repository
public interface BookingRepository extends JpaRepository<Booking,Long> {

}
