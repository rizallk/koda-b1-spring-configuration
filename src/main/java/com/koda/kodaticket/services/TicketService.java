package com.koda.kodaticket.services;

import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.ConcurrentMap;

import org.springframework.stereotype.Service;

import com.koda.kodaticket.dtos.TicketPage;
import com.koda.kodaticket.exception.TicketRuleViolationException;
import com.koda.kodaticket.models.Ticket;
import com.koda.kodaticket.repositories.TicketRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TicketService {
  private final TicketRepository repository;
  private static final int MAX_PAGE_SIZE = 100;
  private static final BigDecimal MIN_TICKET_PRICE = new BigDecimal("1000");

  public Optional<Ticket> findById(long id) {
    if (id <= 0) {
      throw new IllegalArgumentException("id <= 0");
    }

    return repository.findById(id);
  }

  // Get all wiht pagination
  public TicketPage findPage(long afterId, int size) {
    if (afterId < 0) {
      throw new IllegalArgumentException("Tidak boleh negatif");
    }

    if (size < 1 || size > MAX_PAGE_SIZE) {
      throw new IllegalArgumentException("Page size must between 1 and 100");
    }

    List<Ticket> results = repository.findAfter(afterId, +1);

    boolean hasMore = results.size() > size;
    List<Ticket> items = hasMore ? results.subList(0, size) : results;

    Long nextCursor = hasMore ? items.getLast()
        .id() : null;

    return new TicketPage(items, nextCursor);
  }

  public boolean insertIfAbsent(Ticket ticket) {
    Objects.requireNonNull(ticket, "Ticket tidak boleh null");

    if (ticket.id() <= 0) {
      throw new IllegalArgumentException("Id harus positif");
    }
    if (ticket.eventName() == null || ticket.eventName().isBlank()) {
      throw new IllegalArgumentException("Event name wajib diisi");
    }
    if (ticket.price() == null || ticket.price().compareTo(BigDecimal.ZERO) <= 0) {
      throw new IllegalArgumentException("Price harus lebih dari 0");
    }
    if (ticket.availableStock() < 0) {
      throw new IllegalArgumentException("Stock tidak boleh negatif");
    }

    Ticket normalizedTicket = new Ticket(
        ticket.id(),
        ticket.eventName().trim(),
        ticket.price(),
        ticket.availableStock());

    return repository.insertIfAbsent(normalizedTicket);
  }

  public ConcurrentMap<Long, Ticket> findAll() {
    return repository.findAll();
  }

  public Optional<Ticket> update(
      long id, String eventName, BigDecimal price, int availableStock) {
    validateId(id);
    validatePrice(price);

    Ticket replacement = new Ticket(id, normalizeName(eventName), price, availableStock);

    return repository.update(replacement);
  };

  public boolean deleteById(long id) {
    validateId(id);

    return repository.deleteById(id);
  }

  // ======== Helper methods
  private void validatePrice(BigDecimal price) {
    if (price == null || price.compareTo(MIN_TICKET_PRICE) < 0) {
      throw new TicketRuleViolationException("Minimum ticket price is IDR 1000");
    }
  }

  private String normalizeName(String name) {
    return name == null
        ? null
        : name.strip();
  }

  private void validateId(long id) {
    if (id <= 0) {
      throw new IllegalArgumentException("Ticket ID <= 0");
    }
  }
}