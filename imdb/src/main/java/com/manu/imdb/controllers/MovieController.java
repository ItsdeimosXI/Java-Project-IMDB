package com.manu.imdb.controllers;

import java.lang.foreign.Linker.Option;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.manu.imdb.models.Movie;
import com.manu.imdb.repositories.MovieRepositorie;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PutMapping;



@RestController
@RequestMapping("/api/movies")
public class MovieController {
    @Autowired
    private MovieRepositorie movieRepositorie;

    @CrossOrigin
    @GetMapping
    public List<Movie> GetAllMovie() {
        return movieRepositorie.findAll();
    }

    @CrossOrigin
    @GetMapping("/{id}")
    public ResponseEntity<Movie> GetMovieByID(@PathVariable Long id) {
        Optional<Movie> movie = movieRepositorie.findById(id);
        return movie.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @CrossOrigin
    @PostMapping("/create")
    public ResponseEntity<Movie> createMovie(@RequestBody Movie movie){
        Movie saveMovie = movieRepositorie.save(movie);
        return ResponseEntity.status(HttpStatus.CREATED).body(saveMovie);
    }
    @CrossOrigin
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> DeleteByid(@PathVariable long id) {
       if(!movieRepositorie.existsById(id)){{
        return ResponseEntity.notFound().build();
       }}
       movieRepositorie.deleteById(id);
       return ResponseEntity.noContent().build();
    }
    @CrossOrigin
    @PutMapping("/{id}")
    public ResponseEntity<Movie> putMethodName(@PathVariable Long id, @RequestBody Movie movie) {
        //TODO: process PUT request
        if(!movieRepositorie.existsById(id)){
            return ResponseEntity.notFound().build();
        }
        movie.setId(id);
        Movie putMovie = movieRepositorie.save(movie);
        return ResponseEntity.status(HttpStatus.OK).body(putMovie);
    }

    @CrossOrigin
    @GetMapping("votes/{id}/{rating}")
    public ResponseEntity<Movie> voteMovie(@PathVariable Long id,@PathVariable double rating){
        if(!movieRepositorie.existsById(id)){
            return ResponseEntity.notFound().build();
        }
        Optional<Movie>  optional = movieRepositorie.findById(id);
        Movie movie = optional.get();

        double newRating = ((movie.getVotes() * movie.getRating() + rating) / (movie.getVotes() + 1 ));

        movie.setVotes(movie.getVotes() + 1);

        movie.setRating(newRating);
        
        Movie savemovie = movieRepositorie.save(movie);

        return ResponseEntity.ok(savemovie);
    }
}
