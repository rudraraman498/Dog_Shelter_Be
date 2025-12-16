
package com.dogshelter.dog_shelter.service;

import com.dogshelter.dog_shelter.model.Volunteer;
import com.dogshelter.dog_shelter.repository.VolunteerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class VolunteerService {

    private final VolunteerRepository volunteerRepository;

    @Autowired
    public VolunteerService(VolunteerRepository volunteerRepository) {
        this.volunteerRepository = volunteerRepository;
    }

    public List<Volunteer> getAllVolunteers() {
        return volunteerRepository.findAll();
    }

    public Volunteer getVolunteerById(Long id) {
        return volunteerRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Volunteer not found with id " + id));
    }

    public Volunteer createVolunteer(Volunteer volunteer) {
        return volunteerRepository.save(volunteer);
    }

    public Volunteer updateVolunteer(Long id, Volunteer updated) {
        Volunteer existing = getVolunteerById(id);
        existing.setName(updated.getName());
        existing.setEmail(updated.getEmail());
        existing.setAvailability(updated.getAvailability());
        return volunteerRepository.save(existing);
    }

    public void deleteVolunteer(Long id) {
        volunteerRepository.deleteById(id);
    }
}
