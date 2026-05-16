package com.example.ol.Event;

import com.example.ol.Event.DTO.RequestEventDTO;
import com.example.ol.Event.DTO.ResponseEventDTO;
import com.example.ol.Exceptions.EventNotFoundException;
import com.example.ol.Exceptions.EventNotOpenException;

import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
@AllArgsConstructor
@Service
public class EventService {
    private final EventRepository eventRepository;
    private final ModelMapper modelMapper;

    public ResponseEventDTO createEvent(RequestEventDTO dto){
        Event event = modelMapper.map(dto, Event.class);
        event.setAvailableSpots(dto.getCapacity());
        event.setStatus("OPEN");
        eventRepository.save(event);
        return modelMapper.map(event, ResponseEventDTO.class);
    }
}
