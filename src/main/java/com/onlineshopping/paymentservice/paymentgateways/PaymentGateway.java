package com.onlineshopping.paymentservice.paymentgateways;

public interface PaymentGateway {

    String initiatePayment(Long orderId, String phoneNumber, double amount) throws Exception;
}
