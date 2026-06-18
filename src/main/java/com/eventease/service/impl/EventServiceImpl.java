package com.eventease.service.impl;

import com.eventease.domain.Event;
import com.eventease.exception.ResourceNotFoundException;
import com.eventease.repository.EventRepository;
import com.eventease.service.EventService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Implementation of the EventService interface.
 * Corrected and debugged implementation based on Assessment requirements.
 */
@Service // JUSTIFICATION: Added @Service annotation so that Spring detects this class as a bean and registers it in the Application Context.
public class EventServiceImpl implements EventService {

    private final EventRepository eventRepo;

    // JUSTIFICATION: Replaced field-based dependency injection (@Autowired on a private field) with constructor injection.
    // Constructor injection is the recommended best practice in modern Spring Boot as it enables:
    // 1. Defining fields as 'final' to promote immutability.
    // 2. Easier unit testing without requiring ReflectionTestUtils or running a Spring container.
    // 3. Guaranteeing that the service is never instantiated in an invalid/partially initialized state.
    @Autowired
    public EventServiceImpl(EventRepository eventRepo) {
        this.eventRepo = eventRepo;
    }

    @Override
    public Event createEvent(Event event) {
        // JUSTIFICATION: Fixed logic and validation issues.
        // 1. The original condition `event.getTitle().length() < 0` was logically incorrect because a String's length is always >= 0.
        //    Thus, the validation check would never trigger.
        // 2. The original code did not check if event or title was null, which would result in a NullPointerException.
        // 3. We corrected it by checking for null, followed by checking if the title is empty or contains only whitespace.
        if (event == null) {
            throw new IllegalArgumentException("Event cannot be null");
        }
        if (event.getTitle() == null || event.getTitle().trim().isEmpty()) {
            // JUSTIFICATION: Replaced throwing generic RuntimeException with specific IllegalArgumentException.
            // Throwing more specific built-in or custom exceptions is a best practice, making it easier to capture
            // and format in GlobalExceptionHandler.
            throw new IllegalArgumentException("Event title cannot be null, empty, or blank");
        }

        return eventRepo.save(event);
    }

    @Override
    public Event getEventById(Long id) {
        return eventRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found with id: " + id));
    }
}
