package com.example.movieBookingApplication.Repository;

import com.example.movieBookingApplication.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
@Repository
public interface UserRepository extends JpaRepository<User,Long> {
    Optional<User> findByUsername(String user);
    boolean existsByEmail(String email);
}
