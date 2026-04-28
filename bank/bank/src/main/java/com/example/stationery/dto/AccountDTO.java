package com.example.stationery.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class AccountDTO {

    @NotBlank(message = "Owner cannot be empty")
    private String owner;

    @Positive(message = "Balance must be positive")
    private Double balance;

    @NotNull(message = "Client id is required")
    private Long clientId;
}