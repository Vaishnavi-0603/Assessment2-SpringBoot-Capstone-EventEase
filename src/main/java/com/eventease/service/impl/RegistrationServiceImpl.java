package com.eventease.service.impl;

import com.eventease.domain.Event;
import com.eventease.domain.Registration;
import com.eventease.domain.User;
import com.eventease.exception.ResourceNotFoundException;
import com.eventease.repository.EventRepository;
import com.eventease.repository.RegistrationRepository;
import com.eventease.repository.UserRepository;
import com.eventease.service.RegistrationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
public class RegistrationServiceImpl implements RegistrationService {

    private final RegistrationRepository registrationRepo;
    private final UserRepository userRepo;
    private final EventRepository eventRepo;

    @Autowired
    public RegistrationServiceImpl(RegistrationRepository registrationRepo,
                                   UserRepository userRepo,
                                   EventRepository eventRepo) {
        this.registrationRepo = registrationRepo;
        this.userRepo = userRepo;
        this.eventRepo = eventRepo;
    }

    @Override
    public Registration registerUserToEvent(Long userId, Long eventId) {
        User user = userRepo.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));

        Event event = eventRepo.findById(eventId)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found with id: " + eventId));

        // Check if registration already exists
        if (registrationRepo.findByUserIdAndEventId(userId, eventId).isPresent()) {
            throw new IllegalStateException("User " + user.getName() + " is already registered for event '" + event.getTitle() + "'");
        }

        Registration registration = Registration.builder()
                .user(user)
                .event(event)
                .registrationDate(LocalDate.now())
                .build();

        return registrationRepo.save(registration);
    }

    @Override
    public List<Registration> getRegistrationsByEventId(Long eventId) {
        // Verify event exists first
        if (!eventRepo.existsById(eventId)) {
            throw new ResourceNotFoundException("Event not found with id: " + eventId);
        }
        return registrationRepo.findByEventId(eventId);
    }
}
