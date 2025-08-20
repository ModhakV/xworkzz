package com.xworkz.user.run;

import com.xworkz.user.details.Details;
import com.xworkz.user.validate.UserValidation;

public class StoreUser {
    Details details;

    public boolean addUser(Details details){
         boolean isUserAdded = false;

        UserValidation validation = new UserValidation();
        boolean isAValidUser = validation.isUserValid(details);

        if(isAValidUser){
            this.details = details;

            isUserAdded = true;
        }
        return isUserAdded;
    }

    public void getUserInfo() {
        System.out.println("FirstName: " + details.getFirstName());
        System.out.println("Middle Name: " + details.getMiddleName());
        System.out.println("Last Name: " + details.getLastName());
        System.out.println("Email: " + details.getEmail());
        System.out.println("Gender: " + details.getGender());
        System.out.println("Phone No: " + details.getPhoneNo());
        System.out.println("Alternate Email: " + details.getAlternateEmail());
        System.out.println("Date of Birth: " + details.getDob());
        System.out.println("Password: " + details.getPwd());
        System.out.println("Age: " + details.getAge());
        System.out.println("Existing OS: " + details.getExistingOs());
        System.out.println("OTP: " + details.getOtp());
        System.out.println("Processor: " + details.getProcessor());
        System.out.println("RAM Size: " + details.getRamSize());
        System.out.println("Storage Size: " + details.getStorageSize());
    }
}

