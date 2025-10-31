package com.korean.learningapp.services;


import com.korean.learningapp.payload.SubscriptionDto;
import com.stripe.exception.StripeException;

public interface SubscriptionService {

    String activateSubscription(SubscriptionDto subscriptionDto) throws StripeException;

}
