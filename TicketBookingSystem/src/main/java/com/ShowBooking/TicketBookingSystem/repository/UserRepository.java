package com.ShowBooking.TicketBookingSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ShowBooking.TicketBookingSystem.model.user;

@Repository
public interface UserRepository extends JpaRepository<user,Long>{



}
