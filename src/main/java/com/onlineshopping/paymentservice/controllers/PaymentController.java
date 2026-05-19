package com.onlineshopping.paymentservice.controllers;


import com.onlineshopping.paymentservice.services.PayementService;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    private PayementService paymentservice;


    public PaymentController(PayementService paymentservice) {
        this.paymentservice = paymentservice;
    }

@PostMapping("/initiate/{orderId}")
    public String initatePayment(@PathVariable("orderId") Long orderId) throws Exception
    {
      return paymentservice.initatePayment(orderId);
    }
}
