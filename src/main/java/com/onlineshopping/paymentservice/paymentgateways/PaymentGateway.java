package com.onlineshopping.paymentservice.paymentgateways;

public interface PaymentGateway {

    String initiatePayment(Long orderId) throws Exception;
}
