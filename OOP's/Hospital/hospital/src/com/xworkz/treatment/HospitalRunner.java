package com.xworkz.treatment;

import com.xworkz.treatment.hospital.Hospital;
import com.xworkz.treatment.patients.Patients;

public class HospitalRunner {

    public static void main(String[] args) {
        Patients patient = new Patients();

        patient.setFirstName("John");
        patient.setPatientId(1001);
        patient.setAge(23);
        patient.setLastName("Doe");
        patient.setPhoneNo(1234567890l);
        patient.setInfectedWith("Cold");

        Hospital hospital = new Hospital();

        boolean isPatientDetailsAdded = hospital.isPatientAdded(patient);
        if(isPatientDetailsAdded){
            hospital.getPatientInfo();
        }
    }
}
