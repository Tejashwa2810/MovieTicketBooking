package com.example.MovieTicketBooking.repository;

import com.example.MovieTicketBooking.entity.Show;
import com.example.MovieTicketBooking.entity.ShowSeat;

import java.util.List;

public interface ShowSeatRepository {
    void save(ShowSeat showSeat);

    List<ShowSeat> findSeatsByShow(Show show);

    List<Show> findAllShowsByMovie(String movieName);
}
