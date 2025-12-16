package com.dogshelter.dog_shelter.service;

// src/main/java/com/example/demo/service/AppointmentServiceImpl.java


import com.dogshelter.dog_shelter.model.Appointment;
import com.dogshelter.dog_shelter.repository.AppointmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class AppointmentService {

    @Autowired
    private AppointmentRepository repo;


    public List<Appointment> getAll() {
        return repo.findAll();
    }


    public Appointment getById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Appointment not found: " + id));
    }


    public Appointment create(Appointment appointment) {
        return repo.save(appointment);
    }


    public Appointment update(Long id, Appointment appointment) {
        Appointment existing = getById(id);
        existing.setDogId(appointment.getDogId());
        existing.setDogName(appointment.getDogName());
        existing.setName(appointment.getName());
        existing.setEmail(appointment.getEmail());
        existing.setPhone(appointment.getPhone());
        existing.setAppointmentDate(appointment.getAppointmentDate());
        existing.setComments(appointment.getComments());
        return repo.save(existing);
    }


    public void delete(Long id) {
        repo.deleteById(id);
    }
}
