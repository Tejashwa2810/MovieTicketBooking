package com.example.MovieTicketBooking.service;

import com.example.MovieTicketBooking.entity.Booking;
import com.example.MovieTicketBooking.entity.Show;
import com.example.MovieTicketBooking.entity.ShowSeat;
import com.example.MovieTicketBooking.entity.User;
import com.example.MovieTicketBooking.enums.SeatStatus;
import com.example.MovieTicketBooking.repository.ShowSeatRepository;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class SeatService {
    private ShowSeatRepository showSeatRepository;
    private BookingService bookingService;

    public SeatService(ShowSeatRepository showSeatRepository, BookingService bookingService){
        this.showSeatRepository = showSeatRepository;
        this.bookingService = bookingService;
    }

    public void addSeat(ShowSeat showSeat){
        showSeatRepository.save(showSeat);
    }

    public List<ShowSeat> getAvailableSeatsByShow(Show show){
        System.out.println("getAvailableSeatsByShow() method started");
        List<ShowSeat> showSeats = showSeatRepository.findSeatsByShow(show);
        List<ShowSeat> availableSeats = new ArrayList<>();

        for(ShowSeat showSeat : showSeats){
            if(showSeat.getSeatStatus().equals(SeatStatus.AVAILABLE)){
                availableSeats.add(showSeat);
            }
        }

        System.out.println(availableSeats);
        return availableSeats;
    }

    public Booking bookSeats(List<ShowSeat> seats, User user) {

        System.out.println("bookSeats() method started");

        Long userId = user.getId();

        for (ShowSeat seat : seats) {

            validateSeatLock(seat);

            if (seat.getSeatStatus() != SeatStatus.AVAILABLE) {
                throw new RuntimeException("Seat unavailable");
            }

            seat.setSeatStatus(SeatStatus.LOCKED);
            seat.setLockedBy(userId);
            seat.setExpiry(LocalDateTime.now().plusMinutes(5));
        }

        Booking seatBooking = bookingService.createBooking(seats, user);

        for (ShowSeat seat : seats) {

            seat.setSeatStatus(SeatStatus.BOOKED);
            seat.setLockedBy(null);
            seat.setExpiry(null);
        }

        System.out.println(seatBooking);

        return seatBooking;
    }

    private void validateSeatLock(ShowSeat seat) {

        if (seat.getSeatStatus() == SeatStatus.LOCKED
                && seat.getExpiry().isBefore(LocalDateTime.now())) {

            seat.setSeatStatus(SeatStatus.AVAILABLE);
            seat.setLockedBy(null);
            seat.setExpiry(null);
        }
    }
}
