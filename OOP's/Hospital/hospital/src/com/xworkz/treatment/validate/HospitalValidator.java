package com.xworkz.treatment.validate;

import com.xworkz.treatment.patients.Patients;

public class HospitalValidator {
    public boolean validatePatientInfo(Patients patient){
        boolean isPatientInfoValid = false;
        boolean isPatientIdValid = false;
        boolean isFirstNameValid = false;
        boolean isLastNameValid = false;
        boolean isPhoneNoValid = false;
        boolean isAgeValid = false;
        boolean isInfectionValid = false;

        if(patient.getPatientId() != 0) {
            isPatientIdValid = true;
        }else System.out.println("Ivalid patient ID");

        if(patient.getFirstName() != null && !patient.getFirstName().isEmpty()){
            isFirstNameValid = true;
        }else System.out.println("First Name is not valid");

        if(patient.getLastName() != null && !patient.getLastName().isEmpty()){
            isLastNameValid = true;
        }else System.out.println("Last name not valid");

        if(patient.getPhoneNo() != 0){
            isPhoneNoValid = true;
        }else System.out.println("Phone number not valid");

        if(patient.getAge() != 0){
            isAgeValid = true;
        }else System.out.println("Age not valid");

        if(patient.getInfectedWith() != null && !patient.getInfectedWith().isEmpty()){
            isInfectionValid = true;
        }else System.out.println("Give a valid infection");

        if(isPatientIdValid && isAgeValid && isInfectionValid && isPhoneNoValid && isFirstNameValid && isLastNameValid){
            isPatientInfoValid = true;
        }else System.out.println("Information is not valid");


    return isPatientInfoValid;
    }
}
