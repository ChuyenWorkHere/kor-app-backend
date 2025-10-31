package com.korean.learningapp.controllers;

import com.korean.learningapp.payload.SubscriptionDto;
import com.korean.learningapp.services.SubscriptionService;
import com.korean.learningapp.utils.CustomResponse;
import com.stripe.exception.StripeException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class SubscriptionController {

    @Autowired
    private SubscriptionService subscriptionService;

    @PostMapping("/users/subscription/activate")
    public ResponseEntity<?> activateSubscription(@RequestBody SubscriptionDto subscriptionDto) throws StripeException {
        String response = subscriptionService.activateSubscription(subscriptionDto);
        return CustomResponse.success(HttpStatus.CREATED, response);
    }
}
