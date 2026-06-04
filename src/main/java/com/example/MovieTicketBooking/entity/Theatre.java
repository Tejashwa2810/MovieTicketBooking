package com.example.MovieTicketBooking.entity;

public class Theatre {
    private static Long counter = 0L;
    private Long id;
    private String theatreName;
    private String city;

    public Theatre(String theatreName, String city) {
        this.id = ++counter;
        this.theatreName = theatreName;
        this.city = city;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTheatreName() {
        return theatreName;
    }

    public void setTheatreName(String theatreName) {
        this.theatreName = theatreName;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    @Override
    public String toString() {
        return "Theatre{" +
                "id=" + id +
                ", theatreName='" + theatreName + '\'' +
                ", city='" + city + '\'' +
                '}';
    }
}
