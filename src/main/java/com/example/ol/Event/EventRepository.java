package com.example.ol.Event;

import jakarta.validation.constraints.NotBlank;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventRepository extends JpaRepository<Event, Long> {
    boolean existsByTitle(@NotBlank(message = "Ingresar un titulo") String title);
}
