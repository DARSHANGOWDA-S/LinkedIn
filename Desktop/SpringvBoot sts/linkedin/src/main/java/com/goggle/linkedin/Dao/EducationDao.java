package com.goggle.linkedin.Dao;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.goggle.linkedin.Repository.EducationRepository;
import com.goggle.linkedin.entity.Education;

@Repository
public class EducationDao {

    private final EducationRepository repository;

    @Autowired
    public EducationDao(EducationRepository repository) {
        this.repository = repository;
    }

    // Save a single education entry
    public Education saveEducation(Education e) {
        return repository.save(e);
    }

    // Fetch all education entries
    public java.awt.List findAllEducation() {
        return repository.findAll();
    }

    // Fetch a single education entry by ID
    public Optional<Education> findEducationById(Long id) {
        return repository.findById(id);
    }

    // Delete an education entry by ID
    public void deleteEducationById(Long id) {
        repository.deleteById(id);
    }
}
