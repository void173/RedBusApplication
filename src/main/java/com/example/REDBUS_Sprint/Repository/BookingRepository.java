package com.example.REDBUS_Sprint.Repository;

import com.example.REDBUS_Sprint.Entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository extends JpaRepository<Booking,Integer> {
}
