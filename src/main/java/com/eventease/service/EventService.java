package com.eventease.service;

import com.eventease.domain.Event;

public interface EventService {
    Event createEvent(Event event);
    Event getEventById(Long id);
}
