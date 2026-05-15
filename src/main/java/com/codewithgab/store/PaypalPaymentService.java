package com.codewithgab.store;

import org.springframework.stereotype.Service;

@Service
public class PaypalPaymentService implements PaymentService{
    @Override
    public void processPayment(double amount) {
        System.out.println("Processing payment with PayPal...");
        System.out.println("Amount: " + amount );
    }
}
