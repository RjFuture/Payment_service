package com.onlineshopping.paymentservice.paymentgateways;

import com.stripe.StripeClient;
import com.stripe.exception.StripeException;
import com.stripe.model.PaymentLink;
import com.stripe.model.Price;
import com.stripe.model.Product;
import com.stripe.param.PaymentLinkCreateParams;
import com.stripe.param.PriceCreateParams;
import com.stripe.param.ProductCreateParams;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class StripePaymentgateway implements PaymentGateway{
    @Value("${stripe.key}")
    private String apiKey;

    @Override
    public String initiatePayment(Long orderId) throws StripeException {


        StripeClient client = new StripeClient(apiKey);

        ProductCreateParams productCreateParams = ProductCreateParams.builder().setName("water bottle ").build();
        Product product = client.v1().products().create(productCreateParams);

        PriceCreateParams priceCreateParams =
                PriceCreateParams.builder()
                        .setCurrency("USD")
                        .setUnitAmount(30000L)
                        .setProduct(product.getId().toString())
                        .build();

        Price price = client.v1().prices().create(priceCreateParams);

        PaymentLinkCreateParams paymentLinkCreateParams =
                PaymentLinkCreateParams.builder()
                        .addLineItem(
                                PaymentLinkCreateParams.LineItem.builder()
                                        .setPrice(price.getId().toString())
                                        .setQuantity(1L)
                                        .build()
                        ).setAfterCompletion(PaymentLinkCreateParams.AfterCompletion.builder()
                                .setType(PaymentLinkCreateParams.AfterCompletion.Type.REDIRECT)// CALLBACK
                                .setRedirect(PaymentLinkCreateParams.AfterCompletion.Redirect.builder().setUrl("http://scalar.com").build())
                        .build()).build();

        PaymentLink paymentLink = client.v1().paymentLinks().create(paymentLinkCreateParams);
        return paymentLink.getUrl();
    }
}
