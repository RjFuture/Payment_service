package com.onlineshopping.paymentservice.paymentgateways;

public class StripePaymentgateway implements PaymentGateway{

    @Override
    public String initiatePayment(Long orderId, String phoneNumber, double amount) {
        return null;
    }
}
