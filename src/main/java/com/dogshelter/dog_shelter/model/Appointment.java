package com.dogshelter.dog_shelter.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import com.fasterxml.jackson.annotation.JsonFormat;

@Entity
@Table(name = "appointments")
public class Appointment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // link back to the dog
    @Column(name = "dog_id", nullable = false)
    private Long dogId;

    // also store the dog's name for convenience
    @Column(name = "dog_name", nullable = false)
    private String dogName;

    @Column(nullable = false)
    private String name;    // applicant

    @Column(nullable = false)
    private String email;

    private String phone;

    @Column(name = "appointment_date", nullable = false)
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime appointmentDate;

    @Column(columnDefinition = "TEXT")
    private String comments;

    public Appointment() {}

    public Appointment(Long dogId, String dogName,
                       String name, String email, String phone,
                       LocalDateTime appointmentDate, String comments) {
        this.dogId = dogId;
        this.dogName = dogName;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.appointmentDate = appointmentDate;
        this.comments = comments;
    }

    // getters & setters

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getDogId() { return dogId; }
    public void setDogId(Long dogId) { this.dogId = dogId; }

    public String getDogName() { return dogName; }
    public void setDogName(String dogName) { this.dogName = dogName; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public LocalDateTime getAppointmentDate() { return appointmentDate; }
    public void setAppointmentDate(LocalDateTime appointmentDate) { this.appointmentDate = appointmentDate; }

    public String getComments() { return comments; }
    public void setComments(String comments) { this.comments = comments; }
}

