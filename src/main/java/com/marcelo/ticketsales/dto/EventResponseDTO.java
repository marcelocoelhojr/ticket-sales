package com.marcelo.ticketsales.dto;

import com.marcelo.ticketsales.entity.Event;
import com.marcelo.ticketsales.enums.EventType;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class EventResponseDTO {

    private UUID id;
    private String description;
    private EventType type;
    private LocalDateTime date;
    private LocalDateTime startSales;
    private LocalDateTime endSales;
    private Double price;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public static EventResponseDTO fromEntity(Event event) {
        EventResponseDTO dto = new EventResponseDTO();
        dto.setId(event.getId());
        dto.setDescription(event.getDescription());
        dto.setType(event.getType());
        dto.setDate(event.getDate());
        dto.setStartSales(event.getStartSales());
        dto.setEndSales(event.getEndSales());
        dto.setPrice(event.getPrice());
        dto.setCreatedAt(event.getCreatedAt());
        dto.setUpdatedAt(event.getUpdatedAt());
        return dto;
    }
}