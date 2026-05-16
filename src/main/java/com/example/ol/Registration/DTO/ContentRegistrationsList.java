package com.example.ol.Registration.DTO;

import lombok.Getter;
import lombok.Setter;

import java.time.ZonedDateTime;

@Getter
@Setter
public class ContentRegistrationsList {
    private Long id;
    private Long eventId;
    private String eventTitle;
    private String eventDate;
    private ZonedDateTime registeredAt;
    private String status;
}
