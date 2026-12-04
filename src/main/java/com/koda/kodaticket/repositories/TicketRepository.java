package com.koda.kodaticket.repositories;

import java.util.Optional;
import java.util.concurrent.ConcurrentMap;

import org.springframework.stereotype.Repository;

import com.koda.kodaticket.models.Ticket;

@Repository
public interface TicketRepository {
  Optional<Ticket> findById(long id);

  ConcurrentMap<Long, Ticket> findAll();

  boolean insertIfAbsent(Ticket ticket);
}
