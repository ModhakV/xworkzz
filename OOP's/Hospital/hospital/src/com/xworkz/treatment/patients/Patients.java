package com.xworkz.treatment.patients;

public class Patients {

    private int patientId;
    private String firstName;
    private String lastName;
    private long phoneNo;
    private int age;
    private String infectedWith;

    public int getPatientId(){
        return patientId;
    }
    public void setPatientId(int patientId){
        this.patientId = patientId;
    }

    public String getFirstName(){
        return firstName;
    }
    public void setFirstName(String firstName){
        this.firstName = firstName;
    }

    public String getLastName(){
        return lastName;
    }
    public void setLastName(String lastName){
        this.lastName = lastName;
    }

    public long getPhoneNo(){
        return phoneNo;
    }
    public void setPhoneNo(long phoneNo){
        this.phoneNo = phoneNo;
    }

    public int getAge(){
        return age;
    }
    public void setAge(int age){
        this.age = age;
    }

    public String getInfectedWith(){
        return infectedWith;
    }
    public void setInfectedWith(String infectedWith){
        this.infectedWith = infectedWith;
    }
}
