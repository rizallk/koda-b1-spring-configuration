package com.koda.kodaticket.dtos;

import jakarta.validation.constraints.NotBlank;

public record UpdateTicketRequest(
        @NotBlank(message = "Nomor tiket wajib diisi") String ticketNumber,

        @NotBlank(message = "Judul tiket wajib diisi") String title,

        String description,

        @NotBlank(message = "Nama pelapor wajib diisi") String reporterName,

        @NotBlank(message = "Category wajib diisi") String category,

        @NotBlank(message = "Prioritas wajib diisi") String priority,

        @NotBlank(message = "Status wajib diisi") String status) {
}