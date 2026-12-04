package com.koda.kodaticket.repositories;

import java.math.BigDecimal;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import com.koda.kodaticket.models.Ticket;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Repository
public class InMemoryTicketRepository implements TicketRepository {
  private static final Logger log = LoggerFactory.getLogger(InMemoryTicketRepository.class);

  private final ConcurrentMap<Long, Ticket> tickets = new ConcurrentHashMap<>(
      Map.of(
          1L, new Ticket(1L, "Konser Musik Nusantara", new BigDecimal("250000.00"), 100),
          2L, new Ticket(2L, "Seminar Teknologi AI 2026", new BigDecimal("150000.00"), 50),
          3L, new Ticket(3L, "Festival Kuliner Bandung", new BigDecimal("50000.00"), 300)));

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
  public boolean insertIfAbsent(Ticket ticket) {
    return tickets.putIfAbsent(ticket.id(), ticket) == null;
  }

  @Override
  public ConcurrentMap<Long, Ticket> findAll() {
    return tickets;
  }
}
