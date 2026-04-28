package com.example.stationery.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import com.example.stationery.dto.TransactionDTO;

public class NotSameAccountValidator implements ConstraintValidator<NotSameAccount, TransactionDTO> {

    @Override
    public boolean isValid(TransactionDTO dto, ConstraintValidatorContext context) {
        if (dto.getFromAccountId() == null || dto.getToAccountId() == null) {
            return true;
        }
        return !dto.getFromAccountId().equals(dto.getToAccountId());
    }
}
