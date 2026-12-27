package com.example.movieBookingApplication.DTO;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class TheaterDTO {
    @NotBlank
    @Size(max = 100)
    private String theaterName;

    @NotBlank @Size(max = 100)
    private String theaterLocation;

    @NotNull
    @Min(1)
    @Max(1000)

    private Integer theaterCapacity;

    @NotBlank @Size(max = 50)
    private String theaterScreenType;
}
