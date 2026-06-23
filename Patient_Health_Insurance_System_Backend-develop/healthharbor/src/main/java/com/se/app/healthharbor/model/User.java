package com.se.app.healthharbor.model;

import ch.qos.logback.core.net.SyslogOutputStream;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;


@Entity
@Table(name = "userdb")
public class User {

    /**
     * Table: userdb
     * Columns: id, username, password, role, doctor_id, patient_id, insurance_id
     * id -> Auto generated ID
     * username -> Unique username : email id of the user
     * role -> INS, PAT, DOC
     * doctor_id -> ID mapped to doctordb
     * patient_id -> ID mapped to patientdb
     * insurance_id -> ID mapped to insurancedb
     *
     *
     */
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="id") private Integer userId;

    @Email
    @Column(name="username")
    private String username; //username is unique
    @Column(name="password")
    private String password; //password is encrypted
    @Column(name="role") private String role; //INS, PAT, DOC

    /**
     * Security Questions And Answers
     */

    @Column(name="security_ques1")  private String securityQuestion1;
    @Column(name="security_ques2")  private String securityQuestion2;
    @Column(name="security_ans1")  private String securityAnswer1;
    @Column(name="security_ans2") private String securityAnswer2;

    /**
     * Mappings to other tables
     */
    @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JoinColumn(name = "doctor_id")
    private Doctor doctor;

    @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JoinColumn(name = "patient_id")
    private Patient patient;

    @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JoinColumn(name = "insurance_id")
    private InsuranceProvider insuranceProvider;

    public User() {}

    public User(User user) {
        this.setUsername(user.getUsername());
        this.setPassword(user.getPassword());
        this.setRole(user.getRole());
        this.setSecurityQuestion1(user.getSecurityQuestion1());
        this.setSecurityQuestion2(user.getSecurityQuestion2());
        this.setSecurityAnswer1(user.getSecurityAnswer1());
        this.setSecurityAnswer2(user.getSecurityAnswer2());
        this.setDoctor(user.getDoctor());
        this.setPatient(user.getPatient());
        this.setInsuranceProvider(user.getInsuranceProvider());

    }

    /**
     * Getters and Setters
     */

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public void setDoctor(Doctor doctor) {
        this.doctor = doctor;
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }

    public InsuranceProvider getInsuranceProvider() {
        return insuranceProvider;
    }

    public void setInsuranceProvider(InsuranceProvider insuranceProvider) {
        this.insuranceProvider = insuranceProvider;
    }

    public String getSecurityQuestion1() {
        return securityQuestion1;
    }

    public void setSecurityQuestion1(String securityQuestion1) {
        this.securityQuestion1 = securityQuestion1;
    }

    public String getSecurityQuestion2() {
        return securityQuestion2;
    }

    public void setSecurityQuestion2(String securityQuestion2) {
        this.securityQuestion2 = securityQuestion2;
    }

    public String getSecurityAnswer1() {
        return securityAnswer1;
    }

    public void setSecurityAnswer1(String securityAnswer1) {
        this.securityAnswer1 = securityAnswer1;
    }

    public String getSecurityAnswer2() {
        return securityAnswer2;
    }

    public void setSecurityAnswer2(String securityAnswer2) {
        this.securityAnswer2 = securityAnswer2;
    }


    @Override
    public String toString() {
        return "User{" +
                "userId=" + userId +
                ", username='" + username + '\'' +
                ", password='" + password + '\'' +
                ", role='" + role + '\'' +
                ", securityQuestion1='" + securityQuestion1 + '\'' +
                ", securityQuestion2='" + securityQuestion2 + '\'' +
                ", securityAnswer1='" + securityAnswer1 + '\'' +
                ", securityAnswer2='" + securityAnswer2 + '\'' +
                ", doctor=" + doctor +
                ", patient=" + patient +
                ", insuranceProvider=" + insuranceProvider +
                '}';
    }
}
