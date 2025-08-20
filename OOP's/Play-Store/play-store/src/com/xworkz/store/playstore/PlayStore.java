package com.xworkz.store.playstore;

import com.xworkz.store.app.Application;
import com.xworkz.store.validator.AppValidator;

public class PlayStore {
    Application application;
    AppValidator appValidator;

    public boolean addApp(Application application){
        boolean isAppAdded = false;
        boolean isAppInfoValid = false;

        AppValidator valid = new AppValidator();
        isAppInfoValid = valid.playStoreValidator(application);

        if(isAppInfoValid){
            this.application = application;
            isAppAdded = true;
        }
        return isAppAdded;
    }

    public void getAppInfo(){
        System.out.println("App Id is: " + application.getAppId());
    }


}
