package com.eventease.service;

import com.eventease.domain.Registration;
import java.util.List;

public interface RegistrationService {
    Registration registerUserToEvent(Long userId, Long eventId);
    List<Registration> getRegistrationsByEventId(Long eventId);
}
