package com.dogshelter.dog_shelter.repository;

// src/main/java/com/example/demo/repository/AppointmentRepository.java


import com.dogshelter.dog_shelter.model.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
}

