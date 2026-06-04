package com.example.MovieTicketBooking.repository.impl;

import com.example.MovieTicketBooking.entity.Booking;
import com.example.MovieTicketBooking.repository.BookingRepository;

import java.util.HashMap;
import java.util.Map;

public class BookingRepositoryImpl implements BookingRepository {
    Map<Long, Booking> bookingMap = new HashMap<>();

    @Override
    public Booking save(Booking booking){
        return bookingMap.put(booking.getId(), booking);
    }
}
