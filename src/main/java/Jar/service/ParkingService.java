package Jar.service;

import Jar.entity.*;
import Jar.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ParkingService {

    @Autowired
    private SlotRepository slotRepository;

    @Autowired
    private BookingRepository bookingRepository;

    public List<Slot> getAvailableSlots() {
        return slotRepository.findByStatus("AVAILABLE");
    }

    public List<Slot> getAllSlots() {
        return slotRepository.findAll();
    }

    public Slot addSlot(Slot slot) {
        slot.setStatus("AVAILABLE");
        return slotRepository.save(slot);
    }

    public Booking bookSlot(Long slotId, String vehicleNumber) {
        Slot slot = slotRepository.findById(slotId)
                .orElseThrow(() -> new RuntimeException("Slot not found"));

        if (!slot.getStatus().equals("AVAILABLE")) {
            throw new RuntimeException("Slot already booked!");
        }

        slot.setStatus("BOOKED");
        slotRepository.save(slot);

        Booking booking = new Booking(vehicleNumber, slot);
        return bookingRepository.save(booking);
    }

    public void releaseSlot(Long slotId) {
        Slot slot = slotRepository.findById(slotId)
                .orElseThrow(() -> new RuntimeException("Slot not found"));
        slot.setStatus("AVAILABLE");
        slotRepository.save(slot);
    }

    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }
}