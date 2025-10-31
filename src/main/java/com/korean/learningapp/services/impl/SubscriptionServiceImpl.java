package com.korean.learningapp.services.impl;

import com.korean.learningapp.entities.Subscription;
import com.korean.learningapp.entities.SubscriptionPlan;
import com.korean.learningapp.entities.User;
import com.korean.learningapp.exceptions.BadRequestException;
import com.korean.learningapp.exceptions.ResourceNotFoundException;
import com.korean.learningapp.payload.SubscriptionDto;
import com.korean.learningapp.repositories.SubscriptionPlanRepository;
import com.korean.learningapp.repositories.SubscriptionRepository;
import com.korean.learningapp.services.SubscriptionService;
import com.korean.learningapp.utils.AuthUtil;
import com.stripe.Stripe;
import com.stripe.exception.StripeException;
import com.stripe.model.PaymentIntent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Optional;

@Service
public class SubscriptionServiceImpl implements SubscriptionService {

    @Autowired
    private SubscriptionRepository subscriptionRepository;

    @Autowired
    private SubscriptionPlanRepository subscriptionPlanRepository;

    @Autowired
    private AuthUtil authUtil;

    @Value("${stripe.secret.key}")
    private String stripeSecretKey;

    @Override
    public String activateSubscription(SubscriptionDto subscriptionDto){

        Long planId = subscriptionDto.getPlanId();
        SubscriptionPlan plan = subscriptionPlanRepository.findById(planId)
                .orElseThrow(() -> new ResourceNotFoundException(("Gói đăng ký không tồn tại")));

        Stripe.apiKey = stripeSecretKey;
        PaymentIntent paymentIntent = null;
        try {
            paymentIntent = PaymentIntent.retrieve(subscriptionDto.getPaymentIntentId());
        } catch (StripeException e) {
            throw new BadRequestException(e.getMessage());
        }
        if (!"succeeded".equals(paymentIntent.getStatus())) {
            throw new BadRequestException("Thanh toán chưa hoàn tất hoặc không hợp lệ");
        }

        User loggedInUser = authUtil.getLoggedInUser();

        Optional<Subscription> registeredSub = subscriptionRepository.findByUser(loggedInUser.getUserId());
        if(registeredSub.isPresent()){
            throw new BadRequestException("Bạn đã đăng ký gói thành viên!");
        }
        Subscription subscription = new Subscription();
        subscription.setPlan(plan);
        subscription.setUser(loggedInUser);
        subscription.setStartDate(LocalDate.now());
        subscription.setEndDate( plan.getDurationDays() == null ? null : LocalDate.now().plusDays(plan.getDurationDays()));

        subscriptionRepository.save(subscription);
        return "Đăng ký thành công";
    }
}
