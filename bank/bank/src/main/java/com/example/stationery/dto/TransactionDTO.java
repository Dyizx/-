package com.example.stationery.dto;

import com.example.stationery.validation.NotSameAccount;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
@NotSameAccount
public class TransactionDTO {

    @NotNull
    private Long fromAccountId;

    @NotNull
    private Long toAccountId;

    @Positive
    private Double amount;
}
