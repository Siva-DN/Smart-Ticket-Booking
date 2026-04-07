package com.ShowBooking.TicketBookingSystem.model;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "seats")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Seats {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long seatId;

    @Column(nullable = false)
    private String seatNumber;

    private boolean booked;

    @ManyToOne
    @JoinColumn(name = "event_id", nullable = false) // FK column
    @JsonBackReference
    private Events event;

	public void setBooked(boolean b) {
		// TODO Auto-generated method stub
		
	}

	public static boolean isBooked() {
		// TODO Auto-generated method stub
		return false;
	}
}