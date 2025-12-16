package com.dogshelter.dog_shelter.repository;

import com.dogshelter.dog_shelter.model.Volunteer;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;



@Repository
public interface VolunteerRepository extends JpaRepository<Volunteer, Long> {
}
