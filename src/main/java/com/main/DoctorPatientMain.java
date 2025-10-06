package com.main;

import com.entity.Doctor;
import com.entity.Patient;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.ArrayList;
import java.util.List;

public class DoctorPatientMain {

    public static void main(String[] args) {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        cfg.addAnnotatedClass(Doctor.class);
        cfg.addAnnotatedClass(Patient.class);

        SessionFactory sf = cfg.buildSessionFactory();
        Session ss = sf.openSession();
        Transaction tt = ss.beginTransaction();

        Doctor d1 = new Doctor();
        d1.setDoctorName("bhusare");
        d1.setHospitalName("Shree Hospital");
        d1.setPhoneNumber("56787656");
        d1.setEmail("shree@gmail.com");


        Doctor d2 = new Doctor();
        d2.setDoctorName("satpute");
        d2.setHospitalName("deshmukh Hospital");
        d2.setPhoneNumber("567876a56");
        d2.setEmail("deshmukh@gmail.com");

        Patient p1 = new Patient();
        p1.setPatientId(1);
        p1.setPatientName("Atul");
        p1.setDisease("Fever");
        p1.setAddress("Pune");
        p1.setPhoneNumber("9999999999");

        Patient p2 = new Patient();
        p2.setPatientId(2);
        p2.setPatientName("Radhe");
        p2.setDisease("Cold");
        p2.setAddress("Hingoli");
        p2.setPhoneNumber("8888888888");

        List<Doctor> list1 = new ArrayList<>();
        list1.add(d1);
        list1.add(d2);

        p1.setDoc(list1);
        p2.setDoc(list1);

        List<Patient> list2 = new ArrayList<>();

        list2.add(p1);
        list2.add(p2);
        d1.setPat(list2);
        d2.setPat(list2);

        ss.persist(d1);
        ss.persist(d2);


        System.out.println("data is inserted...");

        tt.commit();
        ss.close();

    }

}
