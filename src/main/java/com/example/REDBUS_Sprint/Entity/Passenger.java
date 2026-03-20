package com.example.REDBUS_Sprint.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
public class Passenger {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer pass_id;
    @ManyToOne
    @JoinColumn(name = "booking_id")
    private Booking booking;
    private String pass_name;
    private int pass_age;
    private String contact;
}
