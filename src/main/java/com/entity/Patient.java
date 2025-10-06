package com.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;

import java.util.List;

@Entity
public class Patient {

    @Id
    private int patientId;
    private String patientName;
    private int age;
    private String phoneNumber;
    private String disease;
    private String address;

    @ManyToMany(mappedBy = "pat")
    List<Doctor> doc;

    public int getPatientId() {
        return patientId;
    }

    public void setPatientId(int patientId) {
        this.patientId = patientId;
    }

    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getDisease() {
        return disease;
    }

    public void setDisease(String disease) {
        this.disease = disease;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public List<Doctor> getDoc() {
        return doc;
    }

    public void setDoc(List<Doctor> doc) {
        this.doc = doc;
    }

    public Patient(int patientId, String patientName, int age, String phoneNumber, String disease, String address, List<Doctor> doc) {
        this.patientId = patientId;
        this.patientName = patientName;
        this.age = age;
        this.phoneNumber = phoneNumber;
        this.disease = disease;
        this.address = address;
        this.doc = doc;
    }

    public Patient() {
    }

    @Override
    public String toString() {
        return "Patient{" +
                "patientId=" + patientId +
                ", patientName='" + patientName + '\'' +
                ", age=" + age +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", disease='" + disease + '\'' +
                ", address='" + address + '\'' +
                ", doc=" + doc +
                '}';
    }
}
