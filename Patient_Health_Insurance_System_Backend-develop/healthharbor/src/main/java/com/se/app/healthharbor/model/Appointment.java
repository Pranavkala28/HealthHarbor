package com.se.app.healthharbor.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "appointmentdb")
public class Appointment {

    @Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="id") private Integer id;
    
    @Column(name="doctor_id") private Integer doctorId;
    @Column(name="patient_name") private String patientName;
    @Column(name="patient_email") private String patientEmail;
    @Column(name="appointment_date") private String appointmentDate;
    @Column(name="appointment_time") private String appointmentTime;

    
    public Appointment() {}

    public Appointment(Integer id, Integer doctorId, String patientName, String patientEmail, String appointmentDate, String appointmentTime) {
        this.id = id;
        this.doctorId = doctorId;
        this.patientName = patientName;
        this.patientEmail = patientEmail;
        this.appointmentDate = appointmentDate;
        this.appointmentTime = appointmentTime;
    }

    public Appointment(Integer doctorId, String patientName, String patientEmail, String appointmentDate, String appointmentTime) {
        this.doctorId = doctorId;
        this.patientName = patientName;
        this.patientEmail = patientEmail;
        this.appointmentDate = appointmentDate;
        this.appointmentTime = appointmentTime;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(Integer doctorId) {
        this.doctorId = doctorId;
    }

    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public String getPatientEmail() {
        return patientEmail;
    }

    public void setPatientEmail(String patientEmail) {
        this.patientEmail = patientEmail;
    }

    public String getAppointmentDate() {
        return appointmentDate;
    }

    public void setAppointmentDate(String appointmentDate) {
        this.appointmentDate = appointmentDate;
    }

    public String getAppointmentTime() {
        return appointmentTime;
    }

    public void setAppointmentTime(String appointmentTime) {
        this.appointmentTime = appointmentTime;
    }

    @Override
    public String toString() {
        return "Appointment [appointmentDate=" + appointmentDate + ", appointmentTime=" + appointmentTime
                + ", doctorId=" + doctorId + ", id=" + id + ", patientEmail=" + patientEmail + ", patientName="
                + patientName + "]";
    }

    
    
}
