package com.xworkz.store;

import com.xworkz.store.app.Application;
import com.xworkz.store.playstore.PlayStore;

public class PlaystoreRunner {
    public static void main(String[] args) {
        Application application = new Application();
        application.setAppId(101);
        application.setAppName("Clock");
        application.setAppSize("123 MB");
        application.setDownloads(40000200l);
        application.setOfferedBy("LG");
        application.setUpdatedOn("04-12-2024");
        application.setReleasedOn("12-12-2002");
        application.setReqOs("Android 8 or up");

        PlayStore playStore = new PlayStore();
        boolean add = playStore.addApp(application);
        playStore.getAppInfo();
    }
}
