package com.example.movieBookingApplication.Service;

import com.example.movieBookingApplication.DTO.TheaterDTO;
import com.example.movieBookingApplication.Entity.Theater;
import com.example.movieBookingApplication.Exception.ApiException;
import com.example.movieBookingApplication.Repository.TheaterRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TheaterService {
    @Autowired
    private TheaterRepository theaterRepository;
    public Theater addTheater(TheaterDTO theaterDTO) {
        Theater theater = new Theater();
        theater.setTheaterName(theaterDTO.getTheaterName());
        theater.setTheaterLocation(theaterDTO.getTheaterLocation());
        theater.setTheaterCapacity(theaterDTO.getTheaterCapacity());
        theater.setTheaterScreenType(theaterDTO.getTheaterScreenType());

        return theaterRepository.save(theater);
    }

    public List<Theater> getTheaterByLocation(String location){

        Optional <List <Theater>> theaterList = theaterRepository.findByTheaterLocation(location);
        if (theaterList.isPresent()){
            return theaterList.get();
        }
        else throw ApiException.notFound("No theatre found in " + location);

    }

    public Theater updateTheater(Long id, TheaterDTO theaterDTO) {
        Theater theater = theaterRepository.findById(id).orElseThrow(()-> ApiException.notFound("Theatre not found"));

        theater.setTheaterName(theaterDTO.getTheaterName());
        theater.setTheaterLocation(theaterDTO.getTheaterLocation());
        theater.setTheaterCapacity(theaterDTO.getTheaterCapacity());
        theater.setTheaterScreenType(theaterDTO.getTheaterScreenType());

        return theaterRepository.save(theater);

    }

    public void deleteTheater(Long id) {
        theaterRepository.deleteById(id);
    }
}
