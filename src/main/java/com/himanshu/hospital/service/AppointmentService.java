package com.himanshu.hospital.service;

import com.himanshu.hospital.entity.Appointment;
import com.himanshu.hospital.entity.Doctor;
import com.himanshu.hospital.entity.Patient;
import com.himanshu.hospital.repository.AppointmentRepository;
import com.himanshu.hospital.repository.DoctorRepository;
import com.himanshu.hospital.repository.PatientRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AppointmentService {

    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;
    private final AppointmentRepository appointmentRepository;


    @Transactional
    public Appointment createNewAppointment(Appointment appointment, Long doctorId, Long patientId) {
        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow(() -> new EntityNotFoundException("Doctor not exist with this ID"));
        Patient patient = patientRepository.findById(patientId).orElseThrow(() -> new EntityNotFoundException("Patient not exist with this ID"));

        if (appointment.getId() != null) {
            throw new IllegalArgumentException("Appointment Should Not have");
        }

        appointment.setPatient(patient);
        appointment.setDoctor(doctor);

        patient.getAppointments().add(appointment);

        return appointmentRepository.save(appointment);
    }

    @Transactional
    public Appointment reAssignAppointmentToAnotherDoctor(Long appointmentId, Long doctorId) {
        Appointment appointment = appointmentRepository.findById(appointmentId).orElseThrow();
        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow();

        appointment.setDoctor(doctor); //this will automatically call the update, because it is dirty
        doctor.getAppointments().add(appointment);//just for bidirectional consistency

        return appointment;
    }

}
