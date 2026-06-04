package com.example.MovieTicketBooking.service;

import com.example.MovieTicketBooking.entity.Booking;
import com.example.MovieTicketBooking.entity.Payment;
import com.example.MovieTicketBooking.entity.ShowSeat;
import com.example.MovieTicketBooking.entity.User;
import com.example.MovieTicketBooking.repository.BookingRepository;
import com.example.MovieTicketBooking.strategy.PaymentStrategy;

import java.util.List;

public class BookingService {

    private BookingRepository bookingRepository;
    private PaymentStrategy paymentStrategy;

    public BookingService(BookingRepository bookingRepository, PaymentStrategy paymentStrategy){
        this.bookingRepository = bookingRepository;
        this.paymentStrategy = paymentStrategy;
    }

    public Booking createBooking(List<ShowSeat> seats, User user){
        System.out.println("createBooking() method started");
        int totalPrice = 0;
        for(ShowSeat showSeat : seats){
            totalPrice += showSeat.getSeat().getPrice();
        }

        Payment payment = confirmPayment(totalPrice);

        Booking booking = new Booking(user, seats, payment);
        bookingRepository.save(booking);

        System.out.println(booking);
        return booking;
    }

    public Payment confirmPayment(int amount){
        return paymentStrategy.makePayment(amount);
    }
}
