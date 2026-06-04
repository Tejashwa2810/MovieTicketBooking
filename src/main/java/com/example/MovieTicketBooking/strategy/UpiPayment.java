package com.example.MovieTicketBooking.strategy;

public class UpiPayment implements PaymentInterface{
    @Override
    public int pay(int amount){
        return amount;
    }
}
