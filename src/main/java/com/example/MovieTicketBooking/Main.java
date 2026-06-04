package com.example.MovieTicketBooking;

import com.example.MovieTicketBooking.entity.*;
import com.example.MovieTicketBooking.enums.SeatStatus;
import com.example.MovieTicketBooking.repository.BookingRepository;
import com.example.MovieTicketBooking.repository.MovieRepository;
import com.example.MovieTicketBooking.repository.ShowSeatRepository;
import com.example.MovieTicketBooking.repository.impl.BookingRepositoryImpl;
import com.example.MovieTicketBooking.repository.impl.MovieRepositoryImpl;
import com.example.MovieTicketBooking.repository.impl.ShowSeatRepositoryImpl;
import com.example.MovieTicketBooking.service.BookingService;
import com.example.MovieTicketBooking.service.MovieService;
import com.example.MovieTicketBooking.service.SeatService;
import com.example.MovieTicketBooking.service.ShowService;
import com.example.MovieTicketBooking.strategy.PaymentInterface;
import com.example.MovieTicketBooking.strategy.PaymentStrategy;
import com.example.MovieTicketBooking.strategy.UpiPayment;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args){
        MovieRepository movieRepository = new MovieRepositoryImpl();
        BookingRepository bookingRepository = new BookingRepositoryImpl();
        ShowSeatRepository showSeatRepository = new ShowSeatRepositoryImpl();
        PaymentInterface paymentInterface = new UpiPayment();

        Movie movie1 = new Movie("Harry Potter - Part 1", "Fantasy story about harry's life");
        Movie movie2 = new Movie("Avengers Endgame", "Superheroes movie");
        Movie movie3 = new Movie("Deadpool", "Marvel's movie");
        Movie movie4 = new Movie("Superman: Man of Steel", "Movie about strongest man in the world");
        Movie movie5 = new Movie("Obsession", "Horror movie");
        Movie movie6 = new Movie("Awakening", "Don't know");

        MovieService movieService = new MovieService(movieRepository);
        ShowService showService = new ShowService(showSeatRepository);
        PaymentStrategy paymentStrategy = new PaymentStrategy(paymentInterface);
        BookingService bookingService = new BookingService(bookingRepository, paymentStrategy);
        SeatService seatService = new SeatService(showSeatRepository, bookingService);

        movieService.addMovie(movie1);
        movieService.addMovie(movie2);
        movieService.addMovie(movie3);
        movieService.addMovie(movie4);
        movieService.addMovie(movie5);
        movieService.addMovie(movie6);

        movieService.searchMovie("Avengers Endgame");


        Theatre theatre1 = new Theatre("PVR", "Meerut");

        Screen screen1 = new Screen(theatre1);
        Screen screen2 = new Screen(theatre1);
        Screen screen3 = new Screen(theatre1);
        Screen screen4 = new Screen(theatre1);


        Show show1 = new Show(movie1, screen1, LocalTime.of(13, 0, 0), LocalTime.of(17, 0, 0), LocalDate.of(2026, 6, 4));
        Show show2 = new Show(movie2, screen2, LocalTime.of(15, 0, 0), LocalTime.of(19, 0, 0), LocalDate.of(2026, 6, 4));
        Show show3 = new Show(movie1, screen1, LocalTime.of(10, 30, 0), LocalTime.of(13, 30, 0), LocalDate.of(2026, 6, 5));
        Show show4 = new Show(movie3, screen1, LocalTime.of(9, 15, 0), LocalTime.of(12, 15, 0), LocalDate.of(2026, 6, 6));


        Seat seat1 = new Seat("A1", 250);
        Seat seat2 = new Seat("F3", 370);
        Seat seat3 = new Seat("D2", 450);

        ShowSeat showSeat1 = new ShowSeat(show1, seat1, SeatStatus.AVAILABLE, null, null);
        ShowSeat showSeat2 = new ShowSeat(show3, seat2, SeatStatus.AVAILABLE, null, null);
        seatService.addSeat(showSeat1);
        seatService.addSeat(showSeat2);

        showService.getShows("Harry Potter - Part 1");

        User user1 = new User("Tejashwa Singh", "tej@gmail.com");
        List<ShowSeat> showSeats = new ArrayList<>();
        showSeats.add(showSeat1);
        showSeats.add(showSeat2);

        seatService.bookSeats(showSeats, user1);

    }
}


//    Operations to Perform :-
//    1) SearchMovie()
//    2) getShows()
//    3) getAvailableSeats()
//    4) lockSeats()
//    5) createBooking()
//    6) processPayment()
//    7) confirmBooking()
//    8) releaseSeats()