package com.example.MovieTicketBooking.entity;

public class Movie {
    private static Long counter = 0L;
    private Long id;
    private String movieName;
    private String description;

    public Movie(String movieName, String description) {
        this.id = ++counter;
        this.movieName = movieName;
        this.description = description;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMovieName() {
        return movieName;
    }

    public void setMovieName(String movieName) {
        this.movieName = movieName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return "Movie{" +
                "id=" + id +
                ", movieName='" + movieName + '\'' +
                ", description='" + description + '\'' +
                '}';
    }
}
