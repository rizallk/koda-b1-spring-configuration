package com.koda.kodaticket.repositories;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentMap;

import org.springframework.stereotype.Repository;

import com.koda.kodaticket.models.Ticket;

@Repository
public interface TicketRepository {
  Optional<Ticket> findById(long id);

  ConcurrentMap<Long, Ticket> findAll();

  List<Ticket> findAfter(long afterId, int limit);

  Ticket create(Ticket ticket);

  boolean insertIfAbsent(Ticket ticket);

  Optional<Ticket> update(Ticket ticket);

  boolean deleteById(long id);
}
