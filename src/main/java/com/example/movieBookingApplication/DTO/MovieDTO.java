package com.example.movieBookingApplication.DTO;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDate;

@Data
public class MovieDTO {
    private Long id;

    @NotBlank
    @Size(max = 150)

    private String name;

    @NotBlank
    @Size(max = 255)
    private String description;

    @NotNull
    @Min(1)
    @Max(600)
    private String genre;

    @NotNull
    private Integer duration;

    @NotNull
    private LocalDate releaseDate;

    @NotBlank
    @Size(max = 50)
    private String language;
}
