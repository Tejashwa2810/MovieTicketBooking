package com.example.MovieTicketBooking.repository;

import com.example.MovieTicketBooking.entity.Movie;

public interface MovieRepository {
    void save(Movie movie);

    Movie findByMovie(String movie);
}
