package com.koda.kodaticket.dtos;

import java.math.BigDecimal;

import com.koda.kodaticket.models.Ticket;

public record TicketResponse(
    long id,
    String eventName,
    BigDecimal price,
    int availableStock) {
  public static TicketResponse from(Ticket ticket) {
    return new TicketResponse(ticket.id(), ticket.eventName(), ticket.price(), ticket.availableStock());
  }
}
