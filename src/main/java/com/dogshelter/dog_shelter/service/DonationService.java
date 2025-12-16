package com.dogshelter.dog_shelter.service;


import com.dogshelter.dog_shelter.model.Donation;
import com.dogshelter.dog_shelter.repository.DonationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class DonationService {

    @Autowired
    private DonationRepository repo;


    public List<Donation> getAll() {
        return repo.findAll();
    }


    public Donation getById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Donation not found: " + id));
    }


    public Donation create(Donation donation) {
        return repo.save(donation);
    }


    public Donation update(Long id, Donation donation) {
        Donation existing = getById(id);
        existing.setName(donation.getName());
        existing.setEmail(donation.getEmail());
        existing.setAmount(donation.getAmount());
        return repo.save(existing);
    }


    public void delete(Long id) {
        repo.deleteById(id);
    }
}
