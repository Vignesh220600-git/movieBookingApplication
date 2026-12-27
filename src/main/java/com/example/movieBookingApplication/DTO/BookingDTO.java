package com.example.movieBookingApplication.DTO;

import com.example.movieBookingApplication.Entity.BookingStatus;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class BookingDTO {
    @NotNull
    @Min(1)
    @Max(10)
    private Integer numberOfSeats;

    private LocalDateTime bookingTime;

    private Double price;

    private BookingStatus bookingStatus;

    @NotEmpty
    private List<String> seatNumbers;

    @NotNull
    @Positive
    private Long show_id;
}
