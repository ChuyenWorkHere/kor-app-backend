package com.korean.learningapp.services;

import com.korean.learningapp.payload.SubscriptionPlanDto;

import java.util.List;

public interface SubscriptionPlanService {

    SubscriptionPlanDto createSubscriptionPlan(SubscriptionPlanDto subscriptionPlanDto);

    List<SubscriptionPlanDto> getSubcriptionPlans();
}
