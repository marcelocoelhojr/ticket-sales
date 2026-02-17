package com.marcelo.ticketsales.dto;

import com.marcelo.ticketsales.enums.SaleStatus;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.UUID;

@Data
public class SaleRequestDTO {

    @NotNull(message = "ID do usuario e obrigatorio")
    private UUID userId;

    @NotNull(message = "ID do evento e obrigatorio")
    private UUID eventId;

    private SaleStatus saleStatus;
}