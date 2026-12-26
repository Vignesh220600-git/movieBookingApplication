package com.example.movieBookingApplication.Entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

import java.security.PrivateKey;
import java.util.List;

@Entity
@Data
public class Theater{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String theaterName;
    private String theaterLocation;
    private Integer theaterCapacity;
    private String theaterScreenType;

    @JsonIgnore
    @OneToMany(mappedBy = "theater", fetch = FetchType.LAZY)
    private List <Show> show;



}


