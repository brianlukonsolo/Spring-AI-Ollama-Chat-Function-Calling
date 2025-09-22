package com.brianlukonsolo.dto;

import jakarta.validation.constraints.NotBlank;

public record StockPriceRequest(
        @NotBlank(message = "company must not be blank")
        String company
) {}