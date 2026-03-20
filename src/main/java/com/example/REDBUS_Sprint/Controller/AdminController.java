package com.example.REDBUS_Sprint.Controller;

import com.example.REDBUS_Sprint.Entity.Bus;
import com.example.REDBUS_Sprint.Service.BusService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/admin")
public class AdminController {
    @Autowired
    private BusService busService;

    @PostMapping("/addBus")
    public ResponseEntity<Bus> addBus(@RequestBody Bus bus){
        return ResponseEntity.ok(busService.createBus(bus));
    }

}
