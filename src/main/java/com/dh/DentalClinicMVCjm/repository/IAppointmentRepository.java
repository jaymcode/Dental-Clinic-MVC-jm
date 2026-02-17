package com.dh.DentalClinicMVCjm.repository;

import com.dh.DentalClinicMVCjm.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IAppointmentRepository extends JpaRepository<Appointment, Long> {
}
