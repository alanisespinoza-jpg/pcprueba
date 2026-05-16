package com.example.ol.Event;

import com.example.ol.Event.DTO.RequestEventDTO;
import com.example.ol.Event.DTO.ResponseEventDTO;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@AllArgsConstructor
@RestController
@RequestMapping("/events")
public class EventController {
    public final EventService eventService;

    @PostMapping
    public ResponseEntity<ResponseEventDTO> create(@Valid @RequestBody RequestEventDTO dto){
        return ResponseEntity.status(201).body(eventService.createEvent(dto));
    }
}
