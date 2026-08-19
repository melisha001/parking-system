package Jar.controller;

import Jar.entity.*;
import Jar.service.ParkingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/parking")
public class ParkingController {

    @Autowired
    private ParkingService parkingService;

    @GetMapping("/slots")
    public List<Slot> getAllSlots() {
        return parkingService.getAllSlots();
    }

    @GetMapping("/slots/available")
    public List<Slot> getAvailableSlots() {
        return parkingService.getAvailableSlots();
    }

    @PostMapping("/slots")
    public Slot addSlot(@RequestBody Slot slot) {
        return parkingService.addSlot(slot);
    }

    @PostMapping("/book/{slotId}")
    public Booking bookSlot(@PathVariable Long slotId, @RequestParam String vehicleNumber) {
        return parkingService.bookSlot(slotId, vehicleNumber);
    }

    @PutMapping("/release/{slotId}")
    public String releaseSlot(@PathVariable Long slotId) {
        parkingService.releaseSlot(slotId);
        return "Slot released successfully";
    }

    @GetMapping("/bookings")
    public List<Booking> getAllBookings() {
        return parkingService.getAllBookings();
    }
}