package com.koda.kodaticket.dtos;

import java.util.List;

public record TicketPageResponse(
    List<TicketResponse> items,
    Long nextCursor,
    boolean hasMore) {
  public static TicketPageResponse from(TicketPage page) {
    List<TicketResponse> items = page.items().stream().map(TicketResponse::from).toList();

    return new TicketPageResponse(items, page.nextCursor(), page.hasMore());
  }
}
