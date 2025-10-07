package com.himanshu.hospital.repository;

import com.himanshu.hospital.dto.BloodGroupCountResponseEntity;
import com.himanshu.hospital.entity.Patient;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {

    Patient findByName(String name);

    List<Patient> findByNameContaining(String di);


    @Query(value = "select * from patients", nativeQuery = true)
    Page<Patient> findAllPatients(Pageable page);

    @Query("select new com.himanshu.hospital.dto.BloodGroupCountResponseEntity(p.bloodGroup, Count(p)) from Patient p group by p.bloodGroup")
    List<BloodGroupCountResponseEntity> countEachBloodGroupType();

    @Query("select p from Patient p left join fetch p.appointments")
    List<Patient> findAllPatientWithAppointment();
}

