package com.example.REDBUS_Sprint.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer booking_id;
    @ManyToOne
    @JoinColumn(name = "bus_id")
    private Bus bus;
    @ManyToOne
    @JoinColumn(name = "user_id")
    private Users user;
    private Integer seats;
    private int amount;
    private LocalDate date;

    @OneToMany(mappedBy = "booking", cascade = CascadeType.ALL)
    private List<Passenger> passengers;
}
