package com.example.ol.Registration.DTO;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ResponseRegistrationDTO {
    private Long id;
    private Long eventId;
    private String eventTitle;
    private Long userId;
    private String status;
}
