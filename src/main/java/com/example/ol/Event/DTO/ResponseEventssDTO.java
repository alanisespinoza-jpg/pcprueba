package com.example.ol.Event.DTO;

import lombok.Getter;
import lombok.Setter;

import java.time.ZonedDateTime;

@Getter
@Setter
public class ResponseEventssDTO {
    private Long id;
    private String title;
    private String venue;
    private int availableSpots;
    private ZonedDateTime eventDate;
    private String type;
    private String status;


}
