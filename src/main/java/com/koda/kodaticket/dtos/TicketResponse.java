package com.koda.kodaticket.dtos;

import java.time.Instant;

import com.koda.kodaticket.models.Ticket;

public record TicketResponse(
    Long id,
    String ticketNumber,
    String title,
    String description,
    String reporterName,
    String category,
    String priority,
    String status,
    Instant createdAt) {

  public static TicketResponse from(Ticket ticket) {
    return new TicketResponse(
        ticket.id(),
        ticket.ticketNumber(),
        ticket.title(),
        ticket.description(),
        ticket.reporterName(),
        ticket.category(),
        ticket.priority(),
        ticket.status(),
        ticket.createdAt());
  }
}