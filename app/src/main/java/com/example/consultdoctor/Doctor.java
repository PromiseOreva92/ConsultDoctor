package com.example.consultdoctor;

import java.io.Serializable;

public class Doctor implements Serializable {
    private String fullname;
    private String imagepath;

    private String email;
    private String phone;
    private String location;

    private String charge;
    private long doctorId;

    public  Doctor(String fullname,String imagepath,
                   String location,String email, String phone,String charge){
        setImagepath(imagepath);
        setEmail(email);
        setPhone(phone);
        setFullname(fullname);
        setLocation(location);
        setEmail(email);
        setCharge(charge);
    }

    private void setCharge(String charge) {
        this.charge = charge;
    }

    public void setPropertyId(long propertyId){
        this.doctorId = doctorId;
    }
    public void setLocation(String location){
        this.location = location;
    }
    public void setFullname(String fullname){
        this.fullname = fullname;
    }
    public void setImagepath(String imagepath){
        this.imagepath = imagepath;
    }
    public void setPhone(String price){
        this.phone = phone;
    }
    public void setEmail(String email){
        this.email = email;
    }
    public String getFullname(){
        return fullname;
    }
    public String getImagepath(){
        return imagepath;
    }

    public String getPhone(){
        return phone;
    }
    public String getLocation(){
        return location;
    }

    public String getEmail(){
        return email;
    }

    public String getCharge(){
        return charge;
    }

    public long getDoctorId(){
        return doctorId;
    }


}
