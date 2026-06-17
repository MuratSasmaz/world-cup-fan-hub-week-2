package com.cpan228.World.Cup.Event.Hub.model;

import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

public class WatchEvent {

    private Long id;
    private String title;
    private String venue;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    private LocalDateTime eventTime;

    private Integer capacity;
    private Match match;

    public WatchEvent() {
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getVenue() {
        return venue;
    }

    public LocalDateTime getEventTime() {
        return eventTime;
    }

    public Integer getCapacity() {
        return capacity;
    }

    public Match getMatch() {
        return match;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setVenue(String venue) {
        this.venue = venue;
    }

    public void setEventTime(LocalDateTime eventTime) {
        this.eventTime = eventTime;
    }

    public void setCapacity(Integer capacity) {
        this.capacity = capacity;
    }

    public void setMatch(Match match) {
        this.match = match;
    }
}