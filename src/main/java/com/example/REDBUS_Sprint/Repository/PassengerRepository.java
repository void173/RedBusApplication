package com.example.REDBUS_Sprint.Repository;

import com.example.REDBUS_Sprint.Entity.Passenger;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PassengerRepository extends JpaRepository<Passenger,Integer> {
}
