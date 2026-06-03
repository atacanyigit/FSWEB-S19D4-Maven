package com.workintech.s19d1.controller;

import com.workintech.s19d1.entity.Movie;
import com.workintech.s19d1.service.MovieService;
import com.workintech.s19d1.util.HollywoodValidation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/movie")
public class MovieController {

    private final MovieService movieService;

    @Autowired
    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }

    @PostMapping("/")
    public Movie save(@RequestBody Movie movie) {
        log.info("Saving movie: {}", movie);
        // İlişkili actor kaydı burada servis katmanında halledilmelidir
        return movieService.save(movie);
    }

    @GetMapping("/{id}")
    public Movie getById(@PathVariable Long id) {
        HollywoodValidation.checkId(id);
        return movieService.findById(id);
    }
    // Diğer metodlar...
}