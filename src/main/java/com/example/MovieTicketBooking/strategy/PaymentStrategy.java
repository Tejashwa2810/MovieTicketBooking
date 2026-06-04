package com.example.MovieTicketBooking.strategy;

import com.example.MovieTicketBooking.entity.Payment;

public class PaymentStrategy {
    private PaymentInterface paymentInterface;

    public PaymentStrategy(PaymentInterface paymentInterface){
        this.paymentInterface = paymentInterface;
    }

    public Payment makePayment(int amount){
        int paidAmount = paymentInterface.pay(amount);
        Payment payment = new Payment(paidAmount, paymentInterface, "Success");
        return payment;
    }
}
