package com.dogshelter.dog_shelter.service;

import com.dogshelter.dog_shelter.model.Dog;
import com.dogshelter.dog_shelter.repository.DogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class DogService {

    private final DogRepository dogRepository;

    @Autowired
    public DogService(DogRepository dogRepository) {
        this.dogRepository = dogRepository;
    }

    public List<Dog> getAllDogs() {
        return dogRepository.findAll();
    }

    public Dog getDogById(Long id) {
        return dogRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Dog not found with id " + id));
    }

    public Dog createDog(Dog dog) {
        return dogRepository.save(dog);
    }

    public Dog updateDog(Long id, Dog updated) {
        Dog existing = getDogById(id);
        existing.setName(updated.getName());
        existing.setBreed(updated.getBreed());
        existing.setAge(updated.getAge());
        existing.setGender(updated.getGender());
        existing.setPhotoUrl(updated.getPhotoUrl());
        existing.setStatus(updated.getStatus());
        existing.setSize(updated.getSize());
        existing.setPersonality(updated.getPersonality());
        existing.setDescription(updated.getDescription());
        existing.setMedicalInfo(updated.getMedicalInfo());
        return dogRepository.save(existing);
    }

    public void deleteDog(Long id) {
        dogRepository.deleteById(id);
    }
}
