package com.example.movieBookingApplication.Controller;

import com.example.movieBookingApplication.DTO.BookingDTO;
import com.example.movieBookingApplication.Entity.Booking;
import com.example.movieBookingApplication.Entity.BookingStatus;
import com.example.movieBookingApplication.Service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/booking")
public class BookingController {
    @Autowired
    private BookingService bookingService;

    @PostMapping("/create-booking")
    public ResponseEntity<Booking> createBooking(@RequestBody BookingDTO bookingDTO){
        return ResponseEntity.ok(bookingService.createBooking(bookingDTO));
    }

    @GetMapping("/get-user-bookings/{id}")
    public ResponseEntity<List<Booking>> getUserBookings(@PathVariable Long id){
        return ResponseEntity.ok(bookingService.getUserBooking(id));
    }


    @GetMapping("/get-show-bookings/{id}")
    public ResponseEntity<List<Booking>> getShowBookings(@PathVariable Long id){
        return ResponseEntity.ok(bookingService.getShowBooking(id));
    }

    @PutMapping("{id}/confirm")
    public ResponseEntity<Booking>confirmBooking(@PathVariable Long id){
        return ResponseEntity.ok(bookingService.confimrBooking(id));
    }

    @PutMapping("{id}/cancel")
    public ResponseEntity<Booking>cancelBooking(@PathVariable Long id){
        return ResponseEntity.ok(bookingService.cancelBooking(id));
    }

    @GetMapping("get-booking-by-status/{status}")
    public ResponseEntity<List<Booking>> getBookingByStatus(@PathVariable BookingStatus status){
        return ResponseEntity.ok(bookingService.getBookingByStatus("status"));
    }


}
