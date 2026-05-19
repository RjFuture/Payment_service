package com.onlineshopping.paymentservice.services;


import org.springframework.stereotype.Service;

@Service
public class PayementService {


    public String initatePayment(Long orderId)
    {
        // order deatils
        // assume we have order deatils by calling order services
        // make a call to payment gateway(razorpay, paypal, stripe ) to generate the payment link
        return null;
    }

}
