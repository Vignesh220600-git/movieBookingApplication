package com.example.movieBookingApplication.Repository;

import com.example.movieBookingApplication.Entity.Show;
import com.example.movieBookingApplication.Entity.Theater;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ShowRepository extends JpaRepository<Show,Long> {
Optional<List<Show>> findByMovieId(Long id);
Optional<List<Theater>> findByTheaterId(Long id);
}
