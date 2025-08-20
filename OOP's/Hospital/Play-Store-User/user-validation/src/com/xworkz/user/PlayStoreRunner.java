package com.xworkz.user;

import com.xworkz.user.details.Details;
import com.xworkz.user.run.StoreUser;

public class PlayStoreRunner {

    public static void main(String[] args) {
        Details details = new Details();
        details.setFirstName("John");
        details.setMiddleName("Michael");
        details.setLastName("Doe");
        details.setEmail("john.doe@example.com");
        details.setGender("Male");
        details.setPhoneNo(9876543210L);
        details.setAlternateEmail("john.alt@example.com");
        details.setDob("15-08-1995");  // DD-MM-YYYY format
        details.setPwd("SecurePass123");
        details.setAge(29);
        details.setOtp("456789");
        details.setProcessor("Intel i7 11th Gen");
        details.setStorageSize("512GB SSD");
        details.setRamSize("16GB");
        details.setExistingOs("Windows 11");

        StoreUser storeUser = new StoreUser();
        boolean isUserAdded = storeUser.addUser(details);

        if(isUserAdded){
            storeUser.getUserInfo();
        }
    }
}
