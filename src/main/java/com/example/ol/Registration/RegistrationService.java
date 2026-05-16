package com.example.ol.Registration;

import com.example.ol.Event.Event;
import com.example.ol.Event.EventRepository;
import com.example.ol.Exceptions.EventNotFoundException;
import com.example.ol.Exceptions.EventNotOpenException;
import com.example.ol.Registration.DTO.RequestRegistrationDTO;
import com.example.ol.Registration.DTO.ResponseRegistrationDTO;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
@AllArgsConstructor
@Service
public class RegistrationService {
    private final RegistrationRepository registrationRepository;
    private final ModelMapper modelMapper;
    private final EventRepository eventRepository;

    public ResponseRegistrationDTO create(Long evenId, Event event, RequestRegistrationDTO dto){

        eventRepository.findById(evenId).orElseThrow(()-> new EventNotFoundException("Evento no encontrado"));
        if(!event.getStatus().equals("OPEN"))
            throw new EventNotOpenException("Evento no es igual a OPEN");


        Registration registration = modelMapper.map(dto, Registration.class);
        event.setId()
        event.setTitle();


        registrationRepository.save(registration);


        return modelMapper.map(registration, ResponseRegistrationDTO.class);
    }
}
