package com.korean.learningapp.controllers;

import com.korean.learningapp.payload.StripePaymentDto;
import com.korean.learningapp.services.PaymentService;
import com.korean.learningapp.utils.CustomResponse;
import com.stripe.exception.StripeException;
import com.stripe.model.PaymentIntent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @PostMapping("/users/payment/create-payment-intent")
    public ResponseEntity<?> createStripeClientSecret(@RequestBody StripePaymentDto paymentDto) throws StripeException {
        PaymentIntent paymentIntent = paymentService.paymentIntent(paymentDto);
        return CustomResponse.success(HttpStatus.CREATED ,paymentIntent.getClientSecret());
    }

}
