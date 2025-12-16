package com.dogshelter.dog_shelter.model;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "events")
public class Event {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    /**
     * Stored as a UTC timestamp.
     */
    private Instant date;

    private String location;

    @Column(length = 1024)
    private String description;

    // getters & setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String t) { this.title = t; }
    public Instant getDate() { return date; }
    public void setDate(Instant d) { this.date = d; }
    public String getLocation() { return location; }
    public void setLocation(String l) { this.location = l; }
    public String getDescription() { return description; }
    public void setDescription(String d) { this.description = d; }
}

