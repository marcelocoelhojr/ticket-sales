package com.marcelo.ticketsales.service;

import com.marcelo.ticketsales.dto.EventRequestDTO;
import com.marcelo.ticketsales.dto.EventResponseDTO;
import com.marcelo.ticketsales.entity.Event;
import com.marcelo.ticketsales.repository.EventRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class EventService {

    private final EventRepository eventRepository;

    public EventResponseDTO create(EventRequestDTO dto) {
        Event event = Event.builder()
                .description(dto.getDescription())
                .type(dto.getType())
                .date(dto.getDate())
                .startSales(dto.getStartSales())
                .endSales(dto.getEndSales())
                .price(dto.getPrice())
                .build();

        return EventResponseDTO.fromEntity(eventRepository.save(event));
    }

    public List<EventResponseDTO> findAll() {
        return eventRepository.findAll()
                .stream()
                .map(EventResponseDTO::fromEntity)
                .toList();
    }

    public EventResponseDTO findById(UUID id) {
        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Evento nao encontrado"));
        return EventResponseDTO.fromEntity(event);
    }

    public EventResponseDTO update(UUID id, EventRequestDTO dto) {
        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Evento nao encontrado"));

        event.setDescription(dto.getDescription());
        event.setType(dto.getType());
        event.setDate(dto.getDate());
        event.setStartSales(dto.getStartSales());
        event.setEndSales(dto.getEndSales());
        event.setPrice(dto.getPrice());

        return EventResponseDTO.fromEntity(eventRepository.save(event));
    }

    public void delete(UUID id) {
        if (!eventRepository.existsById(id)) {
            throw new RuntimeException("Evento nao encontrado");
        }
        eventRepository.deleteById(id);
    }
}