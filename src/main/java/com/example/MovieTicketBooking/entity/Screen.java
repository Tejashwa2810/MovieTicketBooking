package com.example.MovieTicketBooking.entity;

public class Screen {
    private static Long counter = 0L;
    private Long id;
    private Theatre theatre;

    public Screen(Theatre theatre) {
        this.id = ++counter;
        this.theatre = theatre;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Theatre getTheatre() {
        return theatre;
    }

    public void setTheatre(Theatre theatre) {
        this.theatre = theatre;
    }

    @Override
    public String toString() {
        return "Screen{" +
                "id=" + id +
                ", theatre=" + theatre +
                '}';
    }
}
