package com.rollerspeed.service;

import com.rollerspeed.model.Event;
import com.rollerspeed.repository.EventRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
public class EventService {
    private final EventRepository repo;

    public EventService(EventRepository repo) {
        this.repo = repo;
    }

    public List<Event> findAll() { return repo.findAll(); }
    public Event save(Event e) { return repo.save(e); }
    public Optional<Event> findById(Long id) { return repo.findById(id); }
    public void deleteById(Long id) { repo.deleteById(id); }
}
