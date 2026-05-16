package com.example.ol.Registration;

import com.example.ol.Event.Event;
import com.example.ol.User.User;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.ZonedDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Registration {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name="event_Id")
    private Event event;

    @ManyToOne
    @JoinColumn(name="user_Id")
    private User user;

    private ZonedDateTime registeredAt;

    private String status;
}
