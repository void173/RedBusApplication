package com.example.REDBUS_Sprint.Service;

import com.example.REDBUS_Sprint.Entity.Booking;
import com.example.REDBUS_Sprint.Entity.Bus;
import com.example.REDBUS_Sprint.Entity.Users;
import com.example.REDBUS_Sprint.Exceptions.ResourceNotFoundException;
import com.example.REDBUS_Sprint.Repository.BookingRepository;
import com.example.REDBUS_Sprint.Repository.BusRepository;
import com.example.REDBUS_Sprint.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class BookingService {
    @Autowired
    private BusRepository busRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private BookingRepository bookingRepository;

    public Booking addBooking(Booking booking){
        Optional<Users> user = userRepository.findByUsername(booking.getUser().getUsername());
        if(!user.isPresent()) throw new ResourceNotFoundException("User not found");
        Optional<Bus> bus = busRepository.findByBusName(booking.getBus().getBus_name());
        if (!bus.isPresent()) throw new ResourceNotFoundException("No such Bus Found");

        booking.setUser(user.get());
        booking.setBus(bus.get());
        booking.

    }
}
