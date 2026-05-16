package com.example.ol.Registration.DTO;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RequestRegistrationDTO {
    @NotNull
    private Long eventId;

}
