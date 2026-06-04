package com.example.MovieTicketBooking.strategy;

public class CardPayment implements PaymentInterface{
    @Override
    public int pay(int amount){
        return amount;
    }
}
