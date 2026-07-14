package com.example.healthbridge;

import java.util.Date;

public class patientobj {

    int patientid;
    String fullname;
    int age;
    String gender;
    Date dateofbirth;
    String phonenumber;
    String address;
    String bloodgroup;
    String emergencycontact;
    String allergies;
    String currentmedicines;
    String chronicdisease;
    String previoustreatments;

    public int getPatientid() {
        return patientid;
    }

    public void setPatientid(int patientid) {
        this.patientid = patientid;
    }

    public String getFullname() {
        return fullname;
    }

    public void setFullname(String fullname) {
        this.fullname = fullname;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public Date getDateofbirth() {
        return dateofbirth;
    }

    public void setDateofbirth(Date dateofbirth) {
        this.dateofbirth = dateofbirth;
    }

    public String getPhonenumber() {
        return phonenumber;
    }

    public void setPhonenumber(String phonenumber) {
        this.phonenumber = phonenumber;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getBloodgroup() {
        return bloodgroup;
    }

    public void setBloodgroup(String bloodgroup) {
        this.bloodgroup = bloodgroup;
    }

    public String getEmergencycontact() {
        return emergencycontact;
    }

    public void setEmergencycontact(String emergencycontact) {
        this.emergencycontact = emergencycontact;
    }

    public String getAllergies() {
        return allergies;
    }

    public void setAllergies(String allergies) {
        this.allergies = allergies;
    }

    public String getCurrentmedicines() {
        return currentmedicines;
    }

    public void setCurrentmedicines(String currentmedicines) {
        this.currentmedicines = currentmedicines;
    }

    public String getChronicdisease() {
        return chronicdisease;
    }

    public void setChronicdisease(String chronicdisease) {
        this.chronicdisease = chronicdisease;
    }

    public String getPrevioustreatments() {
        return previoustreatments;
    }

    public void setPrevioustreatments(String previoustreatments) {
        this.previoustreatments = previoustreatments;
    }
}
