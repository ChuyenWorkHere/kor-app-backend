package com.korean.learningapp.services.impl;

import com.korean.learningapp.entities.SubscriptionPlan;
import com.korean.learningapp.payload.SubscriptionPlanDto;
import com.korean.learningapp.repositories.SubscriptionPlanRepository;
import com.korean.learningapp.services.SubscriptionPlanService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SubscriptionPlanServiceImpl implements SubscriptionPlanService {

    @Autowired
    private SubscriptionPlanRepository subPlanRepository;

    @Autowired
    private ModelMapper mapper;

    @Override
    public SubscriptionPlanDto createSubscriptionPlan(SubscriptionPlanDto subscriptionPlanDto) {
        SubscriptionPlan plan = SubscriptionPlan.builder()
                .name(subscriptionPlanDto.getName())
                .description(subscriptionPlanDto.getDescription())
                .price(subscriptionPlanDto.getPrice())
                .durationDays(subscriptionPlanDto.getDurationDays())
                .planType(subscriptionPlanDto.getPlanType())
                .build();

        plan = subPlanRepository.save(plan);

        return mapper.map(plan, SubscriptionPlanDto.class);
    }

    @Override
    public List<SubscriptionPlanDto> getSubcriptionPlans() {
        List<SubscriptionPlan> plans = subPlanRepository.findAll();

        return plans.stream()
                .map(plan -> mapper.map(plan, SubscriptionPlanDto.class))
                .toList();
    }
}
