package com.koda.kodaticket.dtos;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public record UpdateTicketRequest(
    @NotBlank(message = "Event name wajib diisi") String eventName,

    @NotNull(message = "Price wajib diisi") @DecimalMin(value = "0.0", inclusive = false, message = "Price harus lebih dari 0.0") BigDecimal price,

    @PositiveOrZero(message = "Stock tidak boleh negatif") int availableStock) {

}