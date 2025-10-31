package com.korean.learningapp.payload;

import com.korean.learningapp.enums.PlanType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SubscriptionPlanDto {

    private Long planId;

    private String name;
    private String description;

    private Double price;
    private Integer durationDays;
    private PlanType planType;
}
