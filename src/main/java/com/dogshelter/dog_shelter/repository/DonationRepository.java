package com.dogshelter.dog_shelter.repository;



import com.dogshelter.dog_shelter.model.Donation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DonationRepository extends JpaRepository<Donation, Long> {
}

