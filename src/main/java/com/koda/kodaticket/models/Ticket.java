package com.koda.kodaticket.models;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

public record Ticket(
    @Positive(message = "Id harus positif") Long id,

    @NotBlank(message = "Event name wajib diisi") String eventName,

    @NotNull(message = "Price wajib diisi") @DecimalMin(value = "0.0", inclusive = false, message = "Price harus lebih dari 0.0") BigDecimal price,

    @PositiveOrZero(message = "Stock tidak boleh negatif") int availableStock) {
  public Ticket(String eventName, BigDecimal price, int availableStock) {
    this(null, eventName, price, availableStock);
  }
};
