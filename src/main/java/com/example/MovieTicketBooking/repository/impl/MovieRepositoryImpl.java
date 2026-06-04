package com.example.MovieTicketBooking.repository.impl;

import com.example.MovieTicketBooking.entity.Movie;
import com.example.MovieTicketBooking.repository.MovieRepository;

import java.util.HashMap;
import java.util.Map;

public class MovieRepositoryImpl implements MovieRepository {
    Map<Long, Movie> movieMap = new HashMap<>();

    public void save(Movie movie){
        movieMap.put(movie.getId(), movie);
    }

    public Movie findByMovie(String movie){
        for(Map.Entry<Long, Movie> movieEntry : movieMap.entrySet()){
            if(movieEntry.getValue().getMovieName().equalsIgnoreCase(movie)){
                return movieEntry.getValue();
            }
        }
        return null;
    }
}
