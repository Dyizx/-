package com.example.stationery.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Data
public class ClientDTO {

    @NotBlank(message = "Name cannot be empty")
    private String name;

    @Email(message = "Invalid email")
    private String email;
}
