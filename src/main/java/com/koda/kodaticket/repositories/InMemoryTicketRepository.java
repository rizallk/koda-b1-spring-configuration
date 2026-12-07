package com.koda.kodaticket.repositories;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.concurrent.atomic.AtomicLong;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import com.koda.kodaticket.models.Ticket;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Repository
public class InMemoryTicketRepository implements TicketRepository {
  private static final Logger log = LoggerFactory.getLogger(InMemoryTicketRepository.class);

  private final ConcurrentNavigableMap<Long, Ticket> tickets = new ConcurrentSkipListMap<>(
      Map.of(
          1L, new Ticket(1L, "Konser Musik Nusantara", new BigDecimal("250000.00"), 100),
          2L, new Ticket(2L, "Seminar Teknologi AI 2026", new BigDecimal("150000.00"), 50),
          3L, new Ticket(3L, "Festival Kuliner Bandung", new BigDecimal("50000.00"), 300)));

  private final AtomicLong lastId = new AtomicLong(tickets.lastKey());

  @PostConstruct
  void initSeedData() {
    log.info("Ticket repository initialized with {} tickets", tickets.size());
  }

  @PreDestroy
  public void shutdown() {
    log.info("Ticket repository shutting down");
  }

  @Override
  public Optional<Ticket> findById(long id) {
    return Optional.ofNullable(tickets.get(id));
  }

  @Override
  public Ticket insertIfAbsent(Ticket ticket) {
    long id = lastId.incrementAndGet();

    Ticket savedTicket = new Ticket(
        id,
        ticket.eventName(),
        ticket.price(),
        ticket.availableStock());

    tickets.putIfAbsent(id, savedTicket);
    return savedTicket;
  }

  @Override
  public ConcurrentMap<Long, Ticket> findAll() {
    return tickets;
  }

  @Override
  public Optional<Ticket> update(Ticket ticket) {
    Objects.requireNonNull(ticket, "Ticket is required");

    Ticket previous = tickets.replace(ticket.id(), ticket);

    return previous == null ? Optional.empty() : Optional.of(ticket);
  }

  @Override
  public boolean deleteById(long id) {
    return tickets.remove(id) != null;
  }

  @Override
  public List<Ticket> findAfter(long afterId, int limit) {
    if (afterId < 0 || limit < 1 || limit > 100) {
      throw new IllegalArgumentException("Invalid pegination parameter");
    }

    return tickets.tailMap(afterId, false).values().stream().limit(5).toList();
  }
}
