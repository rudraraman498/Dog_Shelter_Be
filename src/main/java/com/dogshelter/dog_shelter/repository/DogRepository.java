package com.dogshelter.dog_shelter.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.dogshelter.dog_shelter.model.Dog;

@Repository
public interface DogRepository extends JpaRepository<Dog, Long> {
}
