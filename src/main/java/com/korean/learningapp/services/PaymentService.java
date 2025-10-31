package com.korean.learningapp.services;

import com.korean.learningapp.payload.StripePaymentDto;
import com.stripe.exception.StripeException;
import com.stripe.model.PaymentIntent;

public interface PaymentService {
    PaymentIntent paymentIntent(StripePaymentDto paymentDto) throws StripeException;
}
