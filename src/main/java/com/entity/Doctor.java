package com.entity;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class Doctor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int doctorId;
    private String doctorName;
    private String email;
    private String phoneNumber;
    private String hospitalName;

    @ManyToMany(cascade = CascadeType.ALL)
    @JoinTable(
            name = "doctor_patient",
            joinColumns = @JoinColumn(name = "doctor_id"),
            inverseJoinColumns = @JoinColumn(name = "patient_id")
    )
    List<Patient> pat;

    public int getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(int doctorId) {
        this.doctorId = doctorId;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public void setDoctorName(String doctorName) {
        this.doctorName = doctorName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getHospitalName() {
        return hospitalName;
    }

    public void setHospitalName(String hospitalName) {
        this.hospitalName = hospitalName;
    }

    public List<Patient> getPat() {
        return pat;
    }

    public void setPat(List<Patient> pat) {
        this.pat = pat;
    }

    public Doctor(int doctorId, String doctorName, String email, String phoneNumber, String hospitalName, List<Patient> pat) {
        this.doctorId = doctorId;
        this.doctorName = doctorName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.hospitalName = hospitalName;
        this.pat = pat;
    }

    public Doctor() {
    }

    @Override
    public String toString() {
        return "Doctor{" +
                "doctorId=" + doctorId +
                ", doctorName='" + doctorName + '\'' +
                ", email='" + email + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", hospitalName='" + hospitalName + '\'' +
                ", pat=" + pat +
                '}';
    }

}
