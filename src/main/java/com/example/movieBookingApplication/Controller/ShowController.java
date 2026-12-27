package com.example.movieBookingApplication.Controller;

import com.example.movieBookingApplication.DTO.ShowDTO;
import com.example.movieBookingApplication.Entity.Show;
import com.example.movieBookingApplication.Entity.Theater;
import com.example.movieBookingApplication.Service.ShowService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import org.springframework.security.access.prepost.PreAuthorize;
@RestController
@RequestMapping("api/show")
public class ShowController {
    @Autowired
    private ShowService showService;

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("create")
    public ResponseEntity<Show> createShow(@RequestBody ShowDTO showDTO) {
        return ResponseEntity.ok(showService.createShow(showDTO));
    }

    @GetMapping("get-all")
    public ResponseEntity<List<Show>> getAllShow() {
        return ResponseEntity.ok(showService.getAllShows());
    }

    @GetMapping("/by-movie/{id}")
    public ResponseEntity<List<Show>> getShowByMovie(@PathVariable Long id) {
        return ResponseEntity.ok(showService.getShowByMovie(id));
    }

    @GetMapping("/by-theater/{id}")
    public ResponseEntity<List<Show>> getShowByTheater(@Valid @PathVariable Long id) {
        return ResponseEntity.ok(showService.getShowByTheater(id));
    }
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/update/{id}")
    public ResponseEntity<Show> updateShow(@PathVariable Long id ,@Valid @RequestBody ShowDTO showDTO){
        return ResponseEntity.ok(showService.updateShow(id,showDTO));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteShow(@PathVariable Long id){
        showService.deleteShow(id);
        return ResponseEntity.ok().build();
    }


}