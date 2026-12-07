package com.koda.kodaticket.exception;

public class InvalidTicketRequestException extends RuntimeException {
  public InvalidTicketRequestException(String message) {
    super(message);
  }
}
