package com.example.ol.Event.DTO;

import jakarta.persistence.Column;
import lombok.Getter;
import lombok.Setter;

import java.time.ZonedDateTime;

@Getter
@Setter
public class ResponseEventDTO {
    private Long id;
    private String title;
    private String venue;

    private int capacity;

    private int availableSpots;

    private ZonedDateTime eventDate;

    private String type;

    private String status;


}
