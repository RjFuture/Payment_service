package com.onlineshopping.paymentservice.services;


import com.onlineshopping.paymentservice.paymentgateways.PaymentGateway;
import com.stripe.exception.StripeException;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class PayementService {

    PaymentGateway paymentGateway;

    PayementService( PaymentGateway paymentGateway)
    {
        this.paymentGateway = paymentGateway;
    }


    public String initatePayment(Long orderId) throws Exception
    {
        // order deatils
        // assume we have order deatils by calling order services
        // make a call to payment gateway(razorpay, paypal, stripe ) to generate the payment link
        return paymentGateway.initiatePayment(orderId);
    }

}
