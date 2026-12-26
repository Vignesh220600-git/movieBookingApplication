package com.example.movieBookingApplication.Repository;

import com.example.movieBookingApplication.Entity.Show;
import com.example.movieBookingApplication.Entity.Theater;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ShowRepository extends JpaRepository<Show,Long> {
Optional<List<Show>> findByMovieId(Long id);
@Lock(LockModeType.PESSIMISTIC_WRITE)
@Query("select s from Show s where s.id = :id")
Optional<Show> findByIdForUpdate(@Param("id") Long id);
List<Show> findByTheaterId(Long id);
}
