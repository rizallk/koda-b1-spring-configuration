package com.koda.kodaticket.controllers;

import java.net.URI;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentMap;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.koda.kodaticket.dtos.TicketPageResponse;
import com.koda.kodaticket.dtos.TicketRequest;
import com.koda.kodaticket.dtos.TicketResponse;
import com.koda.kodaticket.dtos.UpdateTicketRequest;
import com.koda.kodaticket.exception.TicketRuleViolationException;
import com.koda.kodaticket.models.Ticket;
import com.koda.kodaticket.services.TicketService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

@RestController
@RequestMapping("/api/v1/tickets")
public class TicketController {
  private final TicketService service;

  public TicketController(TicketService service) {
    this.service = Objects.requireNonNull(service);
  }

  @GetMapping("/{id}")
  public ResponseEntity<TicketResponse> findById(@PathVariable long id) {
    if (id <= 0) {
      return ResponseEntity.badRequest().build();
    }

    return ResponseEntity.of(service.findById(id).map(TicketResponse::from));
  }

  @GetMapping("/all")
  public ResponseEntity<ConcurrentMap<Long, TicketResponse>> findAll() {
    ConcurrentMap<Long, TicketResponse> response = service.findAll().entrySet().stream()
        .collect(Collectors.toConcurrentMap(Map.Entry::getKey, entry -> TicketResponse.from(entry.getValue())));

    return ResponseEntity.ok(response);
  }

  @GetMapping
  public ResponseEntity<TicketPageResponse> findPage(
      @RequestParam(defaultValue = "0") @PositiveOrZero long afterId,
      @RequestParam(defaultValue = "10") @Min(1) @Max(100) int size) {
    var page = service.findPage(afterId, size);
    var response = TicketPageResponse.from(page);

    return ResponseEntity.ok(response);
  }

  @PostMapping
  public ResponseEntity<TicketResponse> create(@Valid @RequestBody TicketRequest request) {
    Ticket ticket = request.toTicket();
    boolean inserted = service.insertIfAbsent(ticket);

    if (!inserted) {
      return ResponseEntity.status(HttpStatus.CONFLICT).build();
    }

    URI location = ServletUriComponentsBuilder
        .fromCurrentRequest()
        .path("/{id}")
        .buildAndExpand(ticket.id())
        .toUri();

    return ResponseEntity.created(location).body(TicketResponse.from(ticket));
  }

  @PutMapping("/{id}")
  public ResponseEntity<TicketResponse> update(@PathVariable @Positive long id,
      @Valid @RequestBody UpdateTicketRequest req) {
    return ResponseEntity
        .of(service.update(id, req.eventName(), req.price(), req.availableStock()).map(TicketResponse::from));
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(
      @PathVariable @Positive long id) {
    boolean deleted = service.deleteById(id);

    return deleted ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
  }

  // =======================================
  @ExceptionHandler(TicketRuleViolationException.class)
  public ResponseEntity<Map<String, String>> handleBusinessRule(TicketRuleViolationException e) {
    return ResponseEntity.status(422).body(Map.of("message", e.getMessage()));
  }
}