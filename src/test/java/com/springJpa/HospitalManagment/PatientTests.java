package com.springJpa.HospitalManagment;

import com.springJpa.HospitalManagment.entity.Patient;
import com.springJpa.HospitalManagment.repository.PatientRepository;
import com.springJpa.HospitalManagment.service.PatientService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class PatientTests {

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
   private PatientService patientService;

    @Test
    public void testPatientRepository(){
        //List<Patient> patientList = patientRepository.findAll(); //this will leads to N+1 problem , optimizstion will hamper.
        List<Patient> patientList = patientRepository.findAllPatientWithAppointment();
        System.out.println(patientList);

//        Patient p1 = new Patient();
//        patientRepository.save(p1);
    }

//    @Test
//    public void testTranscationMethods(){
//        Patient patient = patientService.getPatientById(1L);
//        System.out.println(patient);
//    }

}
