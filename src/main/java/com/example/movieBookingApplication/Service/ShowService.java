package com.example.movieBookingApplication.Service;

import com.example.movieBookingApplication.DTO.ShowDTO;
import com.example.movieBookingApplication.Entity.Booking;
import com.example.movieBookingApplication.Entity.Movie;
import com.example.movieBookingApplication.Entity.Show;
import com.example.movieBookingApplication.Entity.Theater;
import com.example.movieBookingApplication.Exception.ApiException;
import com.example.movieBookingApplication.Repository.MovieRepository;
import com.example.movieBookingApplication.Repository.ShowRepository;
import com.example.movieBookingApplication.Repository.TheaterRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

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
        Show show = showRepository.findById(id).orElseThrow(()-> ApiException.notFound("Movie not found"));

        Movie movie = movieRepository.findById(showDTO.getMovieId()).orElseThrow(()->new RuntimeException("No Movie found for id " +showDTO.getMovieId()));

        Theater theater = theaterRepository.findById(showDTO.getTheaterId()).orElseThrow(()->new RuntimeException("No Theater found for id " +showDTO.getTheaterId()));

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
}
