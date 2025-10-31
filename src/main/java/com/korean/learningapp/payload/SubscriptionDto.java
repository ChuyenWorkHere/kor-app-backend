package com.korean.learningapp.payload;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SubscriptionDto {

    @NotNull
    @NotBlank
    private Long planId;

    @NotNull
    @NotBlank
    private String paymentIntentId;

}
