package com.example.MovieTicketBooking.strategy;

public class NetBankingPayment implements PaymentInterface{
    @Override
    public int pay(int amount){
        return amount;
    }
}
