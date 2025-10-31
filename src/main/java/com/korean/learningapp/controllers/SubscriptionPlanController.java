package com.korean.learningapp.controllers;

import com.korean.learningapp.payload.SubscriptionPlanDto;
import com.korean.learningapp.services.SubscriptionPlanService;
import com.korean.learningapp.utils.CustomResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class SubscriptionPlanController {

    @Autowired
    private SubscriptionPlanService planService;

    @GetMapping("/users/subscription-plans")
    public ResponseEntity<?> getSubscriptionPlans() {
        List<SubscriptionPlanDto> response = planService.getSubcriptionPlans();

        return CustomResponse.success(HttpStatus.OK ,response);
    }

    @PostMapping("/admin/subscription-plan")
    public ResponseEntity<?> createSubscriptionPlan(@RequestBody SubscriptionPlanDto subscriptionPlanDto) {
        SubscriptionPlanDto response = planService.createSubscriptionPlan(subscriptionPlanDto);

        return CustomResponse.success(HttpStatus.CREATED ,response);
    }



}
