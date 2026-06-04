package com.example.MovieTicketBooking.entity;

import com.example.MovieTicketBooking.enums.SeatStatus;

import java.time.LocalDateTime;

public class ShowSeat {
    private static Long counter = 0L;
    private Long id;
    private Show show;
    private Seat seat;
    private SeatStatus seatStatus;
    private Long lockedBy;
    private LocalDateTime expiry;

    public ShowSeat(Show show, Seat seat, SeatStatus seatStatus, Long lockedBy, LocalDateTime expiry) {
        this.id = ++counter;
        this.show = show;
        this.seat = seat;
        this.seatStatus = seatStatus;
        this.lockedBy = lockedBy;
        this.expiry = expiry;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Show getShow() {
        return show;
    }

    public void setShow(Show show) {
        this.show = show;
    }

    public Seat getSeat() {
        return seat;
    }

    public void setSeat(Seat seat) {
        this.seat = seat;
    }

    public SeatStatus getSeatStatus() {
        return seatStatus;
    }

    public void setSeatStatus(SeatStatus seatStatus) {
        this.seatStatus = seatStatus;
    }

    public Long getLockedBy() {
        return lockedBy;
    }

    public void setLockedBy(Long lockedBy) {
        this.lockedBy = lockedBy;
    }

    public LocalDateTime getExpiry() {
        return expiry;
    }

    public void setExpiry(LocalDateTime expiry) {
        this.expiry = expiry;
    }

    @Override
    public String toString() {
        return "ShowSeat{" +
                "id=" + id +
                ", show=" + show +
                ", seat=" + seat +
                ", seatStatus=" + seatStatus +
                ", lockedBy=" + lockedBy +
                ", expiry=" + expiry +
                '}';
    }
}
