package com.marcelo.ticketsales.dto;

import com.marcelo.ticketsales.enums.EventType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class EventRequestDTO {

    @NotBlank(message = "Descricao e obrigatoria")
    private String description;

    @NotNull(message = "Tipo e obrigatorio")
    private EventType type;

    @NotNull(message = "Data do evento e obrigatoria")
    private LocalDateTime date;

    @NotNull(message = "Data de inicio das vendas e obrigatoria")
    private LocalDateTime startSales;

    @NotNull(message = "Data de fim das vendas e obrigatoria")
    private LocalDateTime endSales;

    @NotNull(message = "Preco e obrigatorio")
    @Positive(message = "Preco deve ser positivo")
    private Double price;
}