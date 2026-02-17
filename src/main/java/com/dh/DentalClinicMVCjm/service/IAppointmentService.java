package com.dh.DentalClinicMVCjm.service;

import com.dh.DentalClinicMVCjm.dto.AppointmentDTO;
import com.dh.DentalClinicMVCjm.entity.Appointment;
import com.dh.DentalClinicMVCjm.exception.ResourceNotFoundException;

import java.util.List;
import java.util.Optional;

public interface IAppointmentService {

    AppointmentDTO save(AppointmentDTO appointmentDTO);
    Optional<AppointmentDTO> findById(Long id) throws ResourceNotFoundException;
    AppointmentDTO update(AppointmentDTO appointmentDTO) throws Exception;
    Optional<AppointmentDTO> delete(Long id) throws ResourceNotFoundException;
    List<AppointmentDTO> findAll();
}
