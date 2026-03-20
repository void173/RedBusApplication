package com.example.REDBUS_Sprint.Repository;

import com.example.REDBUS_Sprint.Entity.Bus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BusRepository extends JpaRepository<Bus,Integer> {
    Optional<Bus> findByBusName(String busName);
}
