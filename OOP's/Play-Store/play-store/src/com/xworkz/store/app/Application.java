package com.xworkz.store.app;

public class Application {
    private int appId;
    private String appName;
    private String updatedOn;
    private long downloads;
    private String appSize;
    private String reqOs;
    private String offeredBy;
    private String releasedOn;


    public int getAppId(){
        return appId;
    }
    public void setAppId(int appId){
        this.appId = appId;
    }

    public long getDownloads() {
        return downloads;
    }

    public void setDownloads(long downloads) {
        this.downloads = downloads;
    }

    public String getAppName(){
        return appName;
    }
    public void setAppName(String appVersion){
        this.appName = appVersion;
    }

    public String getUpdatedOn() {
        return updatedOn;
    }

    public void setUpdatedOn(String updatedOn) {
        this.updatedOn = updatedOn;
    }

    public String getAppSize() {
        return appSize;
    }

    public void setAppSize(String appSize) {
        this.appSize = appSize;
    }

    public String getOfferedBy() {
        return offeredBy;
    }

    public void setOfferedBy(String offeredBy) {
        this.offeredBy = offeredBy;
    }

    public String getReleasedOn() {
        return releasedOn;
    }

    public void setReleasedOn(String releasedOn) {
        this.releasedOn = releasedOn;
    }

    public String getReqOs() {
        return reqOs;
    }

    public void setReqOs(String reqOs) {
        this.reqOs = reqOs;
    }
}
