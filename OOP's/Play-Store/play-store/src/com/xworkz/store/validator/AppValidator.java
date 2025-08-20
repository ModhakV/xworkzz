package com.xworkz.store.validator;

import com.xworkz.store.app.Application;

public class AppValidator {

    Application application;

    public boolean playStoreValidator(Application app){

        boolean isAppValid = false;
        boolean isAppIdValid = false;
        boolean isAppNameValid = false;
        boolean isAppSize = false;
        boolean isDownloadsValid = false;
        boolean isOfferedByValid = false;
        boolean isReleasedOnValid = false;
        boolean isReqOsValid = false;
        boolean isUpdatedOnValid = false;

        if(app.getAppId() != 0){
            isAppIdValid = true;
        }else System.out.println("App ID not valid");

        if(app.getAppName() != null && !app.getAppName().isEmpty()){
            isAppNameValid = true;
        }else System.out.println("App Version not valid");

        if(app.getAppSize() != null && !app.getAppSize().isEmpty()){
            isAppSize = true;
        }else System.out.println("App Size not valid");

        if(app.getDownloads() != 0){
            isDownloadsValid = true;
        }else System.out.println("Downloads not valid");

        if(app.getOfferedBy() != null && !app.getOfferedBy().isEmpty()){
            isOfferedByValid = true;
        }else System.out.println("Offeredby is not valid");

        if(app.getReleasedOn() != null && !app.getReleasedOn().isEmpty()){
            isReleasedOnValid = true;
        }else System.out.println("Released ON is invalid");

        if(app.getReqOs() != null && !app.getReqOs().isEmpty()){
            isReqOsValid = true;
        }else System.out.println("OS not valid");

        if(app.getUpdatedOn() != null && !app.getUpdatedOn().isEmpty()){
            isUpdatedOnValid = true;
        }else System.out.println("Updated is not valid");

        if(isAppIdValid && isAppNameValid && isAppSize && isUpdatedOnValid && isDownloadsValid && isOfferedByValid && isReleasedOnValid && isReqOsValid){
            isAppValid = true;
        }else System.out.println("The App is not valid");

     return isAppValid;
    }
}
