package com.koda.kodaticket.dtos;

import java.util.List;

import com.koda.kodaticket.models.Ticket;

public record TicketPage(
    List<Ticket> items,
    Long nextCursor) {
  public TicketPage {
    items = items == null ? List.of() : List.copyOf(items);
  }

  public boolean hasMore() {
    return nextCursor != null;
  }
}
