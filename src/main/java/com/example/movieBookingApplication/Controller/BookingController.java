package com.example.movieBookingApplication.Controller;

import com.example.movieBookingApplication.DTO.BookingDTO;
import com.example.movieBookingApplication.Entity.Booking;
import com.example.movieBookingApplication.Entity.BookingStatus;
import com.example.movieBookingApplication.Entity.User;
import com.example.movieBookingApplication.Service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/booking")
public class BookingController {
    @Autowired
    private BookingService bookingService;

    @PostMapping("/create-booking")
    public ResponseEntity<Booking> createBooking(@RequestBody BookingDTO bookingDTO,
                                                 @AuthenticationPrincipal User user) {   // CHANGED
        return ResponseEntity.ok(bookingService.createBooking(bookingDTO, user));
    }

    @GetMapping("/my-bookings")   // CHANGED
    public ResponseEntity<List<Booking>> getMyBookings(@AuthenticationPrincipal User user) {
        return ResponseEntity.ok(bookingService.getUserBooking(user.getId()));
    }

    @GetMapping("/get-show-bookings/{id}")
    @PreAuthorize("hasRole('ADMIN')")   // CHANGED
    public ResponseEntity<List<Booking>> getShowBookings(@PathVariable Long id) {
        return ResponseEntity.ok(bookingService.getShowBooking(id));
    }

    @PutMapping("{id}/confirm")
    public ResponseEntity<Booking> confirmBooking(@PathVariable Long id,
                                                  @AuthenticationPrincipal User user) {   // CHANGED
        return ResponseEntity.ok(bookingService.confimrBooking(id, user));
    }

    @PutMapping("{id}/cancel")
    public ResponseEntity<Booking> cancelBooking(@PathVariable Long id,
                                                 @AuthenticationPrincipal User user) {   // CHANGED
        return ResponseEntity.ok(bookingService.cancelBooking(id, user));
    }

    @GetMapping("get-booking-by-status/{status}")
    @PreAuthorize("hasRole('ADMIN')")   // CHANGED
    public ResponseEntity<List<Booking>> getBookingByStatus(@PathVariable BookingStatus status) {
        return ResponseEntity.ok(bookingService.getBookingByStatus(status));
    }
}