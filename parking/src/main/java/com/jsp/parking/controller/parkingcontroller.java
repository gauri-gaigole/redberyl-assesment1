package com.jsp.parking.controller;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import java.util.Optional;

// DTO - data to return
record ZoneAvailability(long zoneId, String zoneName, int totalSpaces, int freeSpaces) {}

interface ParkingAvailabilityService {
    Optional<ZoneAvailability> getAvailability(long zoneId);
}

@RestController
@RequestMapping("/parking/zones")
public class parkingcontroller {

    private final Optional<ParkingAvailabilityService> service;

    // Constructor Injection - as asked in paper
    public parkingcontroller(Optional<ParkingAvailabilityService> service) {
    	this.service = service;
    }

    @GetMapping("/{zoneId}/availability")
    public ResponseEntity<ZoneAvailability> getAvailability(@PathVariable long zoneId) {
        if (zoneId <= 0) {
            return ResponseEntity.badRequest().build();
        }

        // If service is not present -> 404
        if (service.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

  
        return service.get()
                .getAvailability(zoneId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

   
    }

