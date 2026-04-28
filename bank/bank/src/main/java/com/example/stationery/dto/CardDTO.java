package com.example.stationery.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class CardDTO {

    @NotBlank(message = "Card number cannot be empty")
    private String number;

    @Positive(message = "Balance must be positive")
    private Double balance;

    @NotNull(message = "Client id is required")
    private Long clientId;

    @NotNull(message = "Account id is required")
    private Long accountId;
}
