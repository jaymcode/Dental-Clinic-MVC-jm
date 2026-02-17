package com.dh.DentalClinicMVCjm.repository;

import com.dh.DentalClinicMVCjm.entity.Dentist;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface IDentistRepository extends JpaRepository<Dentist, Long> {

    //HQL o JPQL
    //@Query("SELECT d FROM Dentist d WHERE d.registration=?1")
    Optional<Dentist> findByRegistration(Integer registration);

}
