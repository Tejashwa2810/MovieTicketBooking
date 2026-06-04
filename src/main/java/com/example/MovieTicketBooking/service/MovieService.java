package com.example.MovieTicketBooking.service;

import com.example.MovieTicketBooking.entity.Movie;
import com.example.MovieTicketBooking.repository.MovieRepository;

public class MovieService {
    private MovieRepository movieRepository;

    public MovieService(MovieRepository movieRepository){
        this.movieRepository = movieRepository;
    }

    public void addMovie(Movie movie){
        System.out.println("addMovie() method started");
        movieRepository.save(movie);
        System.out.println(movie);
    }

    public Movie searchMovie(String movieName){
        System.out.println("searchMovie() method started");
        Movie searchMovie = movieRepository.findByMovie(movieName);
        System.out.println(searchMovie);
        return searchMovie;
    }
}
