package com.koda.kodaticket.exception;

public class TicketNotFoundException extends RuntimeException {
  public TicketNotFoundException(long id) {
    super("Ticket with ID" + id + "was not found");
  }
}
