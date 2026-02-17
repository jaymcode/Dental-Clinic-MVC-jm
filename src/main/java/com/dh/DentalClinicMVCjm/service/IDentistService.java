package com.dh.DentalClinicMVCjm.service;

import com.dh.DentalClinicMVCjm.entity.Dentist;
import com.dh.DentalClinicMVCjm.exception.ResourceNotFoundException;

import java.util.List;
import java.util.Optional;

public interface IDentistService {

    Dentist save(Dentist dentist);
    Optional<Dentist> findById(Long id);
    void update(Dentist dentist);
    void delete(Long id) throws ResourceNotFoundException;
    List<Dentist> findAll();
    Optional<Dentist> findByRegistration(Integer registration);
}
