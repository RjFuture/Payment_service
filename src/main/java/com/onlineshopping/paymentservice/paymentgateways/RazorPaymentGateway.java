package com.onlineshopping.paymentservice.paymentgateways;


import org.springframework.stereotype.Component;

@Component
public class RazorPaymentGateway implements PaymentGateway{

    @Override
    public String initiatePayment(Long orderId, String phoneNumber, double amount) {
        return null;
    }
}
