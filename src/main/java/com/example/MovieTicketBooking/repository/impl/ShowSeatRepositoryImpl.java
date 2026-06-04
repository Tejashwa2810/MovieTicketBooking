package com.example.MovieTicketBooking.repository.impl;

import com.example.MovieTicketBooking.entity.Seat;
import com.example.MovieTicketBooking.entity.Show;
import com.example.MovieTicketBooking.entity.ShowSeat;
import com.example.MovieTicketBooking.repository.ShowSeatRepository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ShowSeatRepositoryImpl implements ShowSeatRepository {
    Map<Show, List<ShowSeat>> showSeatMap = new HashMap<>();

    @Override
    public void save(ShowSeat showSeat){
        Show show = showSeat.getShow();
        showSeatMap.computeIfAbsent(show, k-> new ArrayList<>()).add(showSeat);
    }

    @Override
    public List<ShowSeat> findSeatsByShow(Show show){
        List<ShowSeat> seats = showSeatMap.get(show);
        return seats;
    }

    @Override
    public List<Show> findAllShowsByMovie(String movieName){
        List<Show> shows = new ArrayList<>();

        for(Map.Entry<Show, List<ShowSeat>> entry : showSeatMap.entrySet()){
            if(entry.getKey().getMovie().getMovieName().equalsIgnoreCase(movieName)){
                shows.add(entry.getKey());
            }
        }

        return shows;
    }
}
