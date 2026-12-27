package com.example.movieBookingApplication.Service;

import com.example.movieBookingApplication.DTO.ShowDTO;
import com.example.movieBookingApplication.Entity.*;
import com.example.movieBookingApplication.Exception.ApiException;
import com.example.movieBookingApplication.Repository.MovieRepository;
import com.example.movieBookingApplication.Repository.ShowRepository;
import com.example.movieBookingApplication.Repository.TheaterRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class ShowService {
    @Autowired
    private ShowRepository showRepository;

    @Autowired
    private TheaterRepository theaterRepository;

    @Autowired
    private MovieRepository movieRepository;
    public Show createShow(ShowDTO showDTO) {
        Movie movie = movieRepository.findById(showDTO.getMovieId()).orElseThrow(()-> ApiException.notFound("Movie not found"));

        Theater theater = theaterRepository.findById(showDTO.getTheaterId()).orElseThrow(()->ApiException.notFound("Theatre not found"));

        checkNoOverlap(null, theater, movie, showDTO.getShowTime());
        Show show = new Show();
        show.setShowTime(showDTO.getShowTime());
        show.setPrice(showDTO.getPrice());
        show.setMovie(movie);
        show.setTheater(theater);

        return showRepository.save(show);

    }

    public List<Show> getAllShows() {
        return showRepository.findAll();
    }

    public List<Show> getShowByMovie(Long movieID) {
        Optional<List<Show>> showLists = showRepository.findByMovieId(movieID);
        if(showLists.isPresent()){
            return showLists.get();
        } else throw ApiException.notFound("No shows for this movie");
    }

    public List<Show> getShowByTheater(Long theaterId) {
        return showRepository.findByTheaterId(theaterId);
    }

    public Show updateShow(Long id, ShowDTO showDTO) {
        Show show = showRepository.findById(id).orElseThrow(()-> ApiException.notFound("Show not found"));

        Movie movie = movieRepository.findById(showDTO.getMovieId()).orElseThrow(()-> ApiException.notFound("Movie not found"));

        Theater theater = theaterRepository.findById(showDTO.getTheaterId()).orElseThrow(()-> ApiException.notFound("Theatre not found"));

        boolean booked = show.getBooking().stream()
                .anyMatch(b -> b.getBookingStatus() != BookingStatus.CANCELLED);
        boolean changed = !show.getShowTime().equals(showDTO.getShowTime())
                || !show.getTheater().getId().equals(theater.getId())
                || !show.getMovie().getId().equals(movie.getId());
        if (booked && changed) {
            throw ApiException.conflict("Can't change a show that has bookings");
        }

        checkNoOverlap(id, theater, movie, showDTO.getShowTime());
        show.setPrice(showDTO.getPrice());
        show.setShowTime(showDTO.getShowTime());
        show.setMovie(movie);
        show.setTheater(theater);

        return showRepository.save(show);


    }

    public void deleteShow(Long id) {
        if(!showRepository.existsById(id)){
             throw ApiException.notFound("Show not found");
        }
        List <Booking> bookings = showRepository.findById(id).get().getBooking();
        if(!bookings.isEmpty()){
            throw ApiException.conflict("Can't delete a show with bookings");
        }
        showRepository.deleteById(id);
    }

    private void checkNoOverlap(Long showId, Theater theater, Movie movie, LocalDateTime start) {
        LocalDateTime end = start.plusMinutes(movie.getDuration());
        boolean overlaps = showRepository.findByTheaterId(theater.getId()).stream()
                .filter(o -> !o.getId().equals(showId))
                .anyMatch(o -> start.isBefore(o.getShowTime().plusMinutes(o.getMovie().getDuration()))
                        && o.getShowTime().isBefore(end));
        if (overlaps) {
            throw ApiException.conflict("The theatre already has a show at that time");
        }
    }
}
