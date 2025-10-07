package com.himanshu.hospital;

import com.himanshu.hospital.entity.Patient;
import com.himanshu.hospital.repository.PatientRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

import java.util.List;

@SpringBootTest
public class PatientTest {

    @Autowired
    private PatientRepository patientRepository;

    @Test
    public void testPatient() {
        Page<Patient> patientPage = patientRepository.findAllPatients(PageRequest.of(0, 5));
        for (Patient p : patientPage) {
            System.out.println(p);
        }
    }

    @Test
    public void testPatientByName() {
//        List<Patient> patients = patientRepository.findByNameContaining("Di");
//        System.out.println(patients);
        List<Patient> patients = patientRepository.findAllPatientWithAppointment();
        for (Patient p : patients) {
            System.out.println(p);
        }

    }

    @Test
    public void testTransactionalMethods() {
//        List<BloodGroupCountResponseEntity> bloodGroupCountList = patientRepository.countEachBloodGroupType();
//        for (BloodGroupCountResponseEntity b : bloodGroupCountList) {
//            System.out.println(b);
//        }

//        List<Patient> allPatients = patientRepository.findAllPatients();
//        for (Patient p : allPatients) {
//            System.out.println(p);
//        }
    }

}
