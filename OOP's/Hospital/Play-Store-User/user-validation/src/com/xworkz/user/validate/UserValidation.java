package com.xworkz.user.validate;

import com.xworkz.user.details.Details;

public class UserValidation {

    Details details;

    public boolean isUserValid(Details details){
        boolean isValidUser = false;
        boolean isFirstNameValid = false;
        boolean isLastnameValid = false;
        boolean isMiddleNameValid = false;
        boolean isEmailValid = false;
        boolean isGenderValid = false;
        boolean isPhoneNoValid = false;
        boolean isAltEmailValid = false;
        boolean isPwdValid = false;
        boolean isDobValid = false;
        boolean isAgeValid = false;
        boolean isOtpValid = false;
        boolean isProcessorValid = false;
        boolean isStorageSizeValid = false;
        boolean isRamSizeValid = false;
        boolean isExistingOsValid = false;

        if(details.getFirstName() != null && !details.getFirstName().isEmpty()){
            isFirstNameValid = true;
        }else System.out.println("First Name required");

        if(details.getLastName() != null && !details.getLastName().isEmpty()){
            isLastnameValid = true;
        }else System.out.println("Last Name required");

        if(details.getMiddleName() != null && !details.getMiddleName().isEmpty()){
            isMiddleNameValid = true;
        }else System.out.println("Middle name invalid");

        if(details.getEmail() != null && !details.getEmail().isEmpty()){
            isEmailValid = true;
        }else System.out.println("Email Invalid");
        if (details.getGender() != null && !details.getGender().isEmpty()) {
            isGenderValid = true;
        } else System.out.println("Gender required");

        if (details.getPhoneNo() > 0 && String.valueOf(details.getPhoneNo()).length() == 10) {
            isPhoneNoValid = true;
        } else System.out.println("Phone number invalid");

        if (details.getAlternateEmail() != null && !details.getAlternateEmail().isEmpty()) {
            isAltEmailValid = true;
        } else System.out.println("Alternate email invalid");

        if (details.getDob() != null && !details.getDob().isEmpty()) {
            isDobValid = true;
        } else System.out.println("DOB required");

        if (details.getPwd() != null && !details.getPwd().isEmpty()) {
            isPwdValid = true;
        } else System.out.println("Password required");

        if (details.getAge() > 0) {
            isAgeValid = true;
        } else System.out.println("Age invalid");

        if (details.getOtp() != null && !details.getOtp().isEmpty()) {
            isOtpValid = true;
        } else System.out.println("OTP invalid");

        if (details.getProcessor() != null && !details.getProcessor().isEmpty()) {
            isProcessorValid = true;
        } else System.out.println("Processor info required");


        if (details.getStorageSize() != null && !details.getStorageSize().isEmpty()) {
            isStorageSizeValid = true;
        } else System.out.println("Storage size required");


        if (details.getRamSize() != null && !details.getRamSize().isEmpty()) {
            isRamSizeValid = true;
        } else System.out.println("RAM size required");

        if (details.getExistingOs() != null && !details.getExistingOs().isEmpty()) {
            isExistingOsValid = true;
        } else System.out.println("Existing OS required");

        if(isAgeValid && isDobValid && isEmailValid && isAltEmailValid && isGenderValid && isPhoneNoValid && isStorageSizeValid && isExistingOsValid && isFirstNameValid && isLastnameValid && isMiddleNameValid && isOtpValid && isProcessorValid && isPwdValid && isRamSizeValid){
            isValidUser = true;
        }
        return isValidUser;
    }
}
