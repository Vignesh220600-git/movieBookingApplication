package com.example.movieBookingApplication.Service;

import com.example.movieBookingApplication.DTO.MovieDTO;
import com.example.movieBookingApplication.Entity.Movie;
import com.example.movieBookingApplication.Exception.ApiException;
import com.example.movieBookingApplication.Repository.MovieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MovieService {
    @Autowired
    private MovieRepository movieRepository;

    public Movie addMovie(MovieDTO movieDTO) {
        Movie movie = new Movie();
        movie.setName(movieDTO.getName());
        movie.setDescription(movieDTO.getDescription());
        movie.setGenre(movieDTO.getGenre());
        movie.setReleaseDate(movieDTO.getReleaseDate());
        movie.setDuration(movieDTO.getDuration());
        movie.setLanguage(movieDTO.getLanguage());

       return movieRepository.save(movie);
    }


    public List<Movie> getAllMovies() {
        return  movieRepository.findAll();
    }

    public List<Movie> getMoviesByGenre(String genre) {
        Optional<List<Movie>> ListOfMovie = movieRepository.findByGenre(genre);
        if(ListOfMovie.isPresent()){
            return ListOfMovie.get();
        } else {
            throw  ApiException.notFound("No movie found for genre " + genre);
        }
    }
    public Movie getMoviesByTitle(String title) {
        Optional<Movie> movie = movieRepository.findByName(title);
        if(movie.isPresent()){
            return movie.get();
        } else {
            throw ApiException.notFound("No movie found with title " + title);
        }
    }

    public List<Movie> getMoviesByLanguage(String language) {
        Optional<List<Movie>> ListOfMovie = movieRepository.findByLanguage(language);
        if(ListOfMovie.isPresent()){
            return ListOfMovie.get();
        } else {
            throw ApiException.notFound("No movie found for language " + language);
        }
    }



    public Movie updateMovie(Long id, MovieDTO movieDTO) {
        Movie movie = movieRepository.findById(id).orElseThrow(()-> ApiException.notFound("Movie not found"));
        movie.setName(movieDTO.getName());
        movie.setDescription(movieDTO.getDescription());
        movie.setGenre(movieDTO.getGenre());
        movie.setReleaseDate(movieDTO.getReleaseDate());
        movie.setDuration(movieDTO.getDuration());
        movie.setLanguage(movieDTO.getLanguage());
        return movieRepository.save(movie);
    }

    public void deleteMovie(Long id) {
        if (!movieRepository.existsById(id)) {
            throw ApiException.notFound("Movie not found");
        }
        movieRepository.deleteById(id);
    }
}
