package com.eventease.controller;

import com.eventease.domain.Registration;
import com.eventease.dto.RegistrationRequestDTO;
import com.eventease.service.RegistrationService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/registrations")
public class RegistrationController {

    private final RegistrationService registrationService;

    @Autowired
    public RegistrationController(RegistrationService registrationService) {
        this.registrationService = registrationService;
    }

    @PostMapping
    public ResponseEntity<Registration> registerUserToEvent(@Valid @RequestBody RegistrationRequestDTO requestDTO) {
        Registration registration = registrationService.registerUserToEvent(requestDTO.getUserId(), requestDTO.getEventId());
        return new ResponseEntity<>(registration, HttpStatus.CREATED);
    }

    @GetMapping("/event/{eventId}")
    public ResponseEntity<List<Registration>> getRegistrationsByEventId(@PathVariable Long eventId) {
        List<Registration> registrations = registrationService.getRegistrationsByEventId(eventId);
        return ResponseEntity.ok(registrations);
    }
}
