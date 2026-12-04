package com.koda.kodaticket.services;

import java.math.BigDecimal;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.ConcurrentMap;

import org.springframework.stereotype.Service;

import com.koda.kodaticket.models.Ticket;
import com.koda.kodaticket.repositories.TicketRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TicketService {
  private final TicketRepository repository;

  public Optional<Ticket> findById(long id) {
    if (id <= 0) {
      throw new IllegalArgumentException("id <= 0");
    }

    return repository.findById(id);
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
    if (ticket.availableStock() <= 0) {
      throw new IllegalArgumentException("Stock harus lebih dari 0");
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
}