package com.example.movieBookingApplication.Entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Data
@Table(name = "shows")
public class Show {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDateTime showTime;
    private double price;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "movie_id" , nullable = false)
    private Movie movie;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "theater_id" , nullable = false)
    private Theater theater;
    @JsonIgnore
    @OneToMany(mappedBy = "show", fetch = FetchType.LAZY)
    private List<Booking> booking;
}
