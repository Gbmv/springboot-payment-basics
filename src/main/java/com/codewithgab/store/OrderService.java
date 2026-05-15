package com.codewithgab.store;

import org.springframework.cache.annotation.CachePut;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

// Bean-> java object managed by the Spring container
@Service // Show to our code how to instantiate the class and manage it as a bean
public class OrderService {

    private PaymentService paymentService;



    // Constructor
    //Open closed pinciple-> For no matter witch class that implements the interface PaymentService this constructor will work
    public OrderService(PaymentService paymentService) {
        this.paymentService = paymentService;

    }

    public void placeOrder() {
        paymentService.processPayment(100.0);
    }

    // Setter
    public void setPaymentService(PaymentService paymentService) {
        this.paymentService = paymentService;
    }




}
