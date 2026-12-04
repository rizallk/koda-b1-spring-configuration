package com.koda.kodaticket.dtos;

import java.math.BigDecimal;

import com.koda.kodaticket.models.Ticket;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record TicketRequest(
    @Positive(message = "Id harus positif") long id,

    @NotBlank(message = "Event name wajib diisi") String eventName,

    @NotNull(message = "Price wajib diisi") @DecimalMin(value = "0.0", inclusive = false, message = "Price harus lebih dari 0.0") BigDecimal price,

    @Positive(message = "Stock harus lebih dari 0") int availableStock) {

  public Ticket toTicket() {
    return new Ticket(id, eventName, price, availableStock);
  }
}