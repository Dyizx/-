package com.example.stationery.exception;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(NotEnoughMoneyException.class)
    public String handleNotEnoughMoney(NotEnoughMoneyException ex, Model model) {
        model.addAttribute("errorMessage", ex.getMessage());
        return "transaction/error";
    }
}
