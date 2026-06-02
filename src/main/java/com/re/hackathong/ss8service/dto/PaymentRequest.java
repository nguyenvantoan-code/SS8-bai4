package com.re.hackathong.ss8service.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PaymentRequest {

    @NotNull
    @Positive
    private Double amount;

    @NotBlank
    private String currency;

    // getter setter
}