package com.example.movieBookingApplication.DTO;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ShowDTO {
    @NotNull
    @Future
    private LocalDateTime showTime;

    @Positive
    private double price;

    @Positive
    private long movieId;

    @Positive
    private long theaterId;
}
