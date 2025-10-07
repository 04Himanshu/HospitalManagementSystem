package com.himanshu.hospital;

import com.himanshu.hospital.entity.Insurance;
import com.himanshu.hospital.entity.Patient;
import com.himanshu.hospital.service.InsuranceService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;

@SpringBootTest
public class InsuranceTests {

    @Autowired
    private InsuranceService insuranceService;

    @Test
    public void insurance() {
        Insurance insurance = Insurance.builder()
                .policyNumber("HDFC_1234")
                .provider("HDFC")
                .validUntil(LocalDate.of(2030, 6, 24))
                .build();
        Patient patient = insuranceService.assignInsuranceToPatient(insurance, 1L);
        System.out.println(patient);


        Patient patient1 = insuranceService.disaccociateInsuranceFromPatient(patient.getId());
        System.out.println(patient1);
    }
}
