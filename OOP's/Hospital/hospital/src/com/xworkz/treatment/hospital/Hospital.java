package com.xworkz.treatment.hospital;

import com.xworkz.treatment.patients.Patients;
import com.xworkz.treatment.validate.HospitalValidator;

public class Hospital {
    Patients patient;

    public boolean isPatientAdded(Patients patient){
        boolean isPatientInfoAdded = false;

        HospitalValidator hospitalValidator = new HospitalValidator();

        boolean isPatientInfoValid = hospitalValidator.validatePatientInfo(patient);

        if(isPatientInfoValid){
            this.patient = patient;
            isPatientInfoAdded = true;
        }


        return isPatientInfoAdded;
    }

    public void getPatientInfo(){
        System.out.println("Patient First Name: " + patient.getFirstName());
    }
}
