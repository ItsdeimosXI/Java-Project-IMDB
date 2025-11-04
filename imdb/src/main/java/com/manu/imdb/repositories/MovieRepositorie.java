package com.manu.imdb.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.manu.imdb.models.Movie;

public interface MovieRepositorie extends JpaRepository<Movie, Long>{
    
    
}
