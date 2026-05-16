package com.example.ol.Event.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.time.ZonedDateTime;

@Getter
@Setter
public class RequestEventDTO {
    @NotBlank(message = "Ingresar un titulo")
    private String title;

    private String description;

    @NotBlank(message = "Ingresar venue")
    private String venue;

    @Size(min=1)
    private int capacity;

    private ZonedDateTime eventDate;
    @Pattern(regexp = "TALK|WORKSHOP|FAIR", message = "Type debe ser TALK, WORKSHOP o FAIR ")
    private String type;
}
