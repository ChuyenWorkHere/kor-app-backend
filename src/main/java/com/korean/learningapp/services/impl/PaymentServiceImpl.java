package com.korean.learningapp.services.impl;

import com.korean.learningapp.payload.StripePaymentDto;
import com.korean.learningapp.services.PaymentService;
import com.stripe.Stripe;
import com.stripe.exception.StripeException;
import com.stripe.model.PaymentIntent;
import com.stripe.param.PaymentIntentCreateParams;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class PaymentServiceImpl implements PaymentService {


    @Value("${stripe.secret.key}")
    private String stripeSercretKey;

    @PostConstruct
    public void stripeInit() {
        Stripe.apiKey = stripeSercretKey;
    }

    @Override
    public PaymentIntent paymentIntent(StripePaymentDto paymentDto) throws StripeException {

        PaymentIntentCreateParams params = PaymentIntentCreateParams.builder()
                .setAmount(Long.valueOf(paymentDto.getAmount()))
                .setCurrency(paymentDto.getCurrency())
                .setAutomaticPaymentMethods(
                        PaymentIntentCreateParams.AutomaticPaymentMethods
                                .builder()
                                .setEnabled(true)
                                .build())
                .build();

        PaymentIntent paymentIntent = PaymentIntent.create(params);

        return paymentIntent;
    }
}
