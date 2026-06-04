package com.example.MovieTicketBooking.entity;

import java.util.List;

public class Booking {
    private static Long counter = 0L;
    private Long id;
    private User user;
    private List<ShowSeat> showSeat;
    private Payment payment;

    public Booking(User user, List<ShowSeat> showSeat, Payment payment) {
        this.id = ++counter;
        this.user = user;
        this.showSeat = showSeat;
        this.payment = payment;
    }

    public static void setCounter(Long counter) {
        Booking.counter = counter;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public List<ShowSeat> getShowSeat() {
        return showSeat;
    }

    public void setShowSeat(List<ShowSeat> showSeat) {
        this.showSeat = showSeat;
    }

    public Payment getPayment() {
        return payment;
    }

    public void setPayment(Payment payment) {
        this.payment = payment;
    }

    @Override
    public String toString() {
        return "Booking{" +
                "id=" + id +
                ", user=" + user +
                ", showSeat=" + showSeat +
                ", payment=" + payment +
                '}';
    }
}
