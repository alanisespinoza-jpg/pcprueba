package com.example.ol.Registration;

import com.example.ol.Event.Event;
import com.example.ol.Registration.DTO.RequestRegistrationDTO;
import com.example.ol.Registration.DTO.ResponseRegistrationDTO;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@AllArgsConstructor
@RestController
@RequestMapping("/registartions")
public class RegistrationController {
    private final RegistrationService registrationService;

    @PostMapping
    public ResponseEntity<ResponseRegistrationDTO> create(@AuthenticationPrincipal Event event, @Valid @RequestBody RequestRegistrationDTO dto){
        return ResponseEntity.status(201).body(registrationService.create(event.getId(), event, dto));

    }

}
