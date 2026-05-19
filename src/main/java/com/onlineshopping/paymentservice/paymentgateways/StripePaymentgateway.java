package com.onlineshopping.paymentservice.paymentgateways;

import com.stripe.StripeClient;
import com.stripe.exception.StripeException;
import com.stripe.model.PaymentLink;
import com.stripe.model.Price;
import com.stripe.param.PaymentLinkCreateParams;
import com.stripe.param.PriceCreateParams;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class StripePaymentgateway implements PaymentGateway{
    @Value("${stripe.key}")
    private String apiKey;

    @Override
    public String initiatePayment(Long orderId, String phoneNumber, double amount) throws StripeException {


        StripeClient client = new StripeClient(apiKey);

        PriceCreateParams priceCreateParams =
                PriceCreateParams.builder()
                        .setCurrency("usd")
                        .setUnitAmount(1000L)
                        .setProduct("1234")
                        .build();

        Price price = client.v1().prices().create(priceCreateParams);

        PaymentLinkCreateParams paymentLinkCreateParams =
                PaymentLinkCreateParams.builder()
                        .addLineItem(
                                PaymentLinkCreateParams.LineItem.builder()
                                        .setPrice(price.getId().toString())
                                        .setQuantity(1L)
                                        .build()
                        )
                        .build();

        PaymentLink paymentLink = client.v1().paymentLinks().create(paymentLinkCreateParams);
        return paymentLink.toString();
    }
}
