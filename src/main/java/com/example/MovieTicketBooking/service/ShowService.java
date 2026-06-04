package com.example.MovieTicketBooking.service;

import com.example.MovieTicketBooking.entity.Show;
import com.example.MovieTicketBooking.repository.ShowSeatRepository;

import java.util.ArrayList;
import java.util.List;

public class ShowService {
    private ShowSeatRepository showSeatRepository;

    public ShowService(ShowSeatRepository showSeatRepository){
        this.showSeatRepository = showSeatRepository;
    }

    public List<Show> getShows(String movieName){
        System.out.println("getShows() method started");
        List<Show> getShows = showSeatRepository.findAllShowsByMovie(movieName);
        System.out.println(getShows);
        return getShows;
    }

    public List<Show> getShowsByCity(String movieName, String city){
        System.out.println("getShowsByCity() method started");
        List<Show> shows = showSeatRepository.findAllShowsByMovie(movieName);
        List<Show> showByCity = new ArrayList<>();

        for(Show show : shows){
            if(show.getScreen().getTheatre().getCity().equalsIgnoreCase(city)){
                showByCity.add(show);
            }
        }

        System.out.println(showByCity);
        return showByCity;
    }
}
