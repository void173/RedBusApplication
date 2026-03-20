package com.example.REDBUS_Sprint.Service;

import com.example.REDBUS_Sprint.Entity.Bus;
import com.example.REDBUS_Sprint.Repository.BusRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BusService {
    @Autowired
    private BusRepository busRepository;

    public Bus createBus(Bus bus){
        return busRepository.save(bus);
    }
}
