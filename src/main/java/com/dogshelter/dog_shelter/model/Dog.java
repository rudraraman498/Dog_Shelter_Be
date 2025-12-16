package com.dogshelter.dog_shelter.model;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "dogs")
public class Dog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String breed;
    private String age;
    private String gender;
    private String photoUrl;
    private String status;
    private String size;

    @Column(length = 1024)
    private String personality;

    @Column(length = 2048)
    private String description;

    @Column(length = 1024)
    private String medicalInfo;

    // getters & setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String n) { this.name = n; }
    public String getBreed() { return breed; }
    public void setBreed(String b) { this.breed = b; }
    public String getAge() { return age; }
    public void setAge(String a) { this.age = a; }
    public String getGender() { return gender; }
    public void setGender(String g) { this.gender = g; }
    public String getPhotoUrl() { return photoUrl; }
    public void setPhotoUrl(String u) { this.photoUrl = u; }
    public String getStatus() { return status; }
    public void setStatus(String s) { this.status = s; }
    public String getSize() { return size; }
    public void setSize(String sz) { this.size = sz; }
    public String getPersonality() { return personality; }
    public void setPersonality(String p) { this.personality = p; }
    public String getDescription() { return description; }
    public void setDescription(String d) { this.description = d; }
    public String getMedicalInfo() { return medicalInfo; }
    public void setMedicalInfo(String m) { this.medicalInfo = m; }
}

