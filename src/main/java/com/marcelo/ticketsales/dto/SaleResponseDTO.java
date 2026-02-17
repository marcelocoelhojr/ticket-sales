package com.marcelo.ticketsales.dto;

import com.marcelo.ticketsales.entity.Sale;
import com.marcelo.ticketsales.enums.SaleStatus;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class SaleResponseDTO {

    private UUID id;
    private UUID userId;
    private UUID eventId;
    private String eventDescription;
    private LocalDateTime saleDate;
    private SaleStatus saleStatus;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public static SaleResponseDTO fromEntity(Sale sale) {
        SaleResponseDTO dto = new SaleResponseDTO();
        dto.setId(sale.getId());
        dto.setUserId(sale.getUserId());
        dto.setEventId(sale.getEvent().getId());
        dto.setEventDescription(sale.getEvent().getDescription());
        dto.setSaleDate(sale.getSaleDate());
        dto.setSaleStatus(sale.getSaleStatus());
        dto.setCreatedAt(sale.getCreatedAt());
        dto.setUpdatedAt(sale.getUpdatedAt());
        return dto;
    }
}