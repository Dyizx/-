package com.example.stationery.validation;

import jakarta.validation.*;
import java.lang.annotation.*;

@Constraint(validatedBy = NotSameAccountValidator.class)
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
public @interface NotSameAccount {

    String message() default "Accounts must be different";

    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
