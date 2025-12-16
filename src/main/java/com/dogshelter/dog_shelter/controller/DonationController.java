package com.dogshelter.dog_shelter.controller;

// src/main/java/com/example/demo/controller/DonationController.java

import com.dogshelter.dog_shelter.model.Donation;
import com.dogshelter.dog_shelter.service.DonationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/donations")
@CrossOrigin
public class DonationController {

    @Autowired
    private DonationService service;

    @GetMapping
    public List<Donation> list() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Donation get(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    public Donation create(@RequestBody Donation donation) {
        return service.create(donation);
    }

    @PutMapping("/{id}")
    public Donation update(@PathVariable Long id, @RequestBody Donation donation) {
        return service.update(id, donation);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
