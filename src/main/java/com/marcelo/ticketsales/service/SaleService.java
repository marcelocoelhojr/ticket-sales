package com.marcelo.ticketsales.service;

import com.marcelo.ticketsales.dto.SaleRequestDTO;
import com.marcelo.ticketsales.dto.SaleResponseDTO;
import com.marcelo.ticketsales.entity.Event;
import com.marcelo.ticketsales.entity.Sale;
import com.marcelo.ticketsales.enums.SaleStatus;
import com.marcelo.ticketsales.repository.EventRepository;
import com.marcelo.ticketsales.repository.SaleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class SaleService {

    private final SaleRepository saleRepository;
    private final EventRepository eventRepository;

    public SaleResponseDTO create(SaleRequestDTO dto) {
        Event event = eventRepository.findById(dto.getEventId())
                .orElseThrow(() -> new RuntimeException("Evento nao encontrado"));

        Sale sale = Sale.builder()
                .userId(dto.getUserId())
                .event(event)
                .saleDate(LocalDateTime.now())
                .saleStatus(dto.getSaleStatus() != null ? dto.getSaleStatus() : SaleStatus.EM_ABERTO)
                .build();

        return SaleResponseDTO.fromEntity(saleRepository.save(sale));
    }

    public List<SaleResponseDTO> findAll() {
        return saleRepository.findAll()
                .stream()
                .map(SaleResponseDTO::fromEntity)
                .toList();
    }

    public SaleResponseDTO findById(UUID id) {
        Sale sale = saleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Venda nao encontrada"));
        return SaleResponseDTO.fromEntity(sale);
    }

    public List<SaleResponseDTO> findByUserId(UUID userId) {
        return saleRepository.findByUserId(userId)
                .stream()
                .map(SaleResponseDTO::fromEntity)
                .toList();
    }

    public SaleResponseDTO update(UUID id, SaleRequestDTO dto) {
        Sale sale = saleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Venda nao encontrada"));

        if (dto.getUserId() != null) sale.setUserId(dto.getUserId());
        if (dto.getEventId() != null) {
            Event event = eventRepository.findById(dto.getEventId())
                    .orElseThrow(() -> new RuntimeException("Evento nao encontrado"));
            sale.setEvent(event);
        }
        if (dto.getSaleStatus() != null) sale.setSaleStatus(dto.getSaleStatus());

        return SaleResponseDTO.fromEntity(saleRepository.save(sale));
    }

    public void delete(UUID id) {
        if (!saleRepository.existsById(id)) {
            throw new RuntimeException("Venda nao encontrada");
        }
        saleRepository.deleteById(id);
    }
}