package com.koda.kodaticket.exception;

public class TicketRuleViolationException extends RuntimeException {
  public TicketRuleViolationException(String message) {
    super(message);
  }
}
