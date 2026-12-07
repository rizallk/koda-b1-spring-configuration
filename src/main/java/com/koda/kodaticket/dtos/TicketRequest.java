package com.koda.kodaticket.dtos;

import com.koda.kodaticket.models.Ticket;

import jakarta.validation.constraints.NotBlank;

public record TicketRequest(
    @NotBlank(message = "Nomor tiket wajib diisi") String ticketNumber,

    @NotBlank(message = "Judul tiket wajib diisi") String title,

    String description,

    @NotBlank(message = "Nama pelapor wajib diisi") String reporterName,

    @NotBlank(message = "Category wajib diisi") String category,

    @NotBlank(message = "Prioritas wajib diisi") String priority,

    String status) {

  public Ticket toTicket() {
    return new Ticket(
        ticketNumber,
        title,
        description,
        reporterName,
        category,
        priority,
        status);
  }
}