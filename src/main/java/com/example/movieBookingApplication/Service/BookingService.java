package com.example.movieBookingApplication.Service;

import com.example.movieBookingApplication.DTO.BookingDTO;
import com.example.movieBookingApplication.Entity.Booking;
import com.example.movieBookingApplication.Entity.BookingStatus;
import com.example.movieBookingApplication.Entity.Show;
import com.example.movieBookingApplication.Entity.User;
import com.example.movieBookingApplication.Exception.ApiException;
import com.example.movieBookingApplication.Repository.BookingRepository;
import com.example.movieBookingApplication.Repository.ShowRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class BookingService {
    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private ShowRepository showRepository;
    @Transactional
    public Booking createBooking(BookingDTO bookingDTO, User user) {
        Show show = showRepository.findByIdForUpdate(bookingDTO.getShow_id()).orElseThrow(()-> ApiException.notFound("Show not found"));
        if (!show.getShowTime().isAfter(LocalDateTime.now())) {
            throw ApiException.badRequest("This show has already started");
        }
        if (new HashSet<>(bookingDTO.getSeatNumbers()).size() != bookingDTO.getSeatNumbers().size()) {
            throw ApiException.badRequest("The same seat is listed more than once");
        }
        if(!isSeatsAvailable(show.getId(),bookingDTO.getNumberOfSeats())){
            throw ApiException.conflict("Not enough seats available");
        }
        if(bookingDTO.getSeatNumbers().size() != bookingDTO.getNumberOfSeats()){
            throw ApiException.badRequest("Seat numbers must match seat count");
        }
        validateDuplicateSeats(show.getId(),bookingDTO.getSeatNumbers());

        Booking booking = new Booking();
        booking.setUser(user);   // the logged-in user
        booking.setShow(show);
        booking.setNumberOfSeats(bookingDTO.getNumberOfSeats());
        booking.setSeatNumbers(bookingDTO.getSeatNumbers());
        booking.setPrice(calculateTotalAmount(show.getPrice(),bookingDTO.getNumberOfSeats()));
        booking.setBookingTime(LocalDateTime.now());
        booking.setBookingStatus(BookingStatus.PENDING);
        return bookingRepository.save(booking);
    }

    public List<Booking> getUserBooking(Long id) {
        return bookingRepository.findByUserId(id);
    }

    public List<Booking> getShowBooking(Long id) {
        return bookingRepository.findByShowId(id);
    }

    public Booking confimrBooking(Long bookingId, User user) {
        Booking booking = bookingRepository.findById(bookingId).orElseThrow(()-> ApiException.notFound("Booking not found"));
        checkOwner(booking, user);
        if (!booking.getShow().getShowTime().isAfter(LocalDateTime.now())) {
            throw ApiException.badRequest("This show has already started");
        }
        if(booking.getBookingStatus() != BookingStatus.PENDING){
            throw ApiException.conflict("Booking is not pending");
        }
        //payment process
        booking.setBookingStatus(BookingStatus.CONFIRMED);
        return bookingRepository.save(booking);
    }

    public Booking cancelBooking(Long bookingId, User user) {
        Booking booking = bookingRepository.findById(bookingId).orElseThrow(()->ApiException.notFound("Booking not found"));
        checkOwner(booking, user);
        validateCancellation(booking);
        booking.setBookingStatus(BookingStatus.CANCELLED);
        return bookingRepository.save(booking);
    }

    public List<Booking> getBookingByStatus(BookingStatus status) {
        return bookingRepository.findByBookingStatus(status);
    }

    private void checkOwner(Booking booking, User user) {
        if (!booking.getUser().getId().equals(user.getId())) {
            throw new AccessDeniedException("This is not your booking");
        }
    }

    public boolean isSeatsAvailable(Long showId, Integer numberOfSeats){
        Show show = showRepository.findById(showId).orElseThrow(()-> ApiException.notFound("Show not found"));
        int bookedSeats = show.getBooking().stream().filter(booking -> booking.getBookingStatus() != BookingStatus.CANCELLED).mapToInt(Booking::getNumberOfSeats).sum();
        return (show.getTheater().getTheaterCapacity() - bookedSeats) >= numberOfSeats;
    }

    private void validateDuplicateSeats(Long showId, List<String> seatNumbers) {
        Show show = showRepository.findById(showId).orElseThrow(()->ApiException.notFound("Show not found"));
        Set<String> occupiedSeats = show.getBooking().stream().filter(b->b.getBookingStatus()!= BookingStatus.CANCELLED).flatMap(b->b.getSeatNumbers().stream()).collect(Collectors.toSet());
        List<String> duplicateSeats = seatNumbers.stream().filter(occupiedSeats::contains).collect(Collectors.toList());
        if(!duplicateSeats.isEmpty()){
            throw 	ApiException.conflict("Seats are already booked");
        }
    }

    public Double calculateTotalAmount(double price, Integer numberOfSeats) {
        return price * numberOfSeats;
    }

    private void validateCancellation(Booking booking) {
        LocalDateTime showTime = booking.getShow().getShowTime();
        LocalDateTime deadLine = showTime.minusHours(2);
        if(LocalDateTime.now().isAfter(deadLine)){
            throw ApiException.badRequest("Too late to cancel this booking");
        }
        if(booking.getBookingStatus() == BookingStatus.CANCELLED){
            throw ApiException.conflict("Booking is already cancelled");
        }
    }
}