package com.example.MovieTicketBooking.entity;

import com.example.MovieTicketBooking.strategy.PaymentInterface;

public class Payment {
    private static Long counter = 0L;
    private Long id;
    private int paidAmount;
    private PaymentInterface paymentInterface;
    private String status;

    public Payment(int paidAmount, PaymentInterface paymentInterface, String status) {
        this.id = ++counter;
        this.paidAmount = paidAmount;
        this.paymentInterface = paymentInterface;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public int getPaidAmount() {
        return paidAmount;
    }

    public void setPaidAmount(int paidAmount) {
        this.paidAmount = paidAmount;
    }

    public PaymentInterface getPaymentInterface() {
        return paymentInterface;
    }

    public void setPaymentInterface(PaymentInterface paymentInterface) {
        this.paymentInterface = paymentInterface;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Payment{" +
                "id=" + id +
                ", paidAmount=" + paidAmount +
                ", paymentInterface=" + paymentInterface +
                ", status='" + status + '\'' +
                '}';
    }
}
