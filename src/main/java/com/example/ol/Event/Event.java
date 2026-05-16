package com.example.ol.Event;

import com.example.ol.Registration.Registration;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.ZonedDateTime;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Event {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    private String description;
    @Column(nullable = false)
    private String venue;

    private int capacity;

    private int availableSpots;

    private ZonedDateTime eventDate;

    private String type;

    private String status;

    @OneToMany(mappedBy = "event")
    private List<Registration> registrations;
}
