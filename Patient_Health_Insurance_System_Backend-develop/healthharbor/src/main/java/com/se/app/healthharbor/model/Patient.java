package com.se.app.healthharbor.model;

import com.se.app.util.ProfileType;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "patientdb")
public class Patient{

    @Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="patient_id") private Integer patientId;

    /**
     * Common fields for all users
     */
    @Column(name="first_name") private String firstName;
    @Column(name="last_name") private String lastName;
    @Column(name="gender") private String gender;
    @Column(name="date_of_birth") private String dateOfBirth;
    @Column(name="phone_number") private Integer phoneNumber;
    @Column(name="city") private String city;
    @Column(name="country") private String country;

    /**
     * Patient specific fields
     */

    public Patient() {}

    /**
     * Getters and setters
     */

    public Integer getPatientId() {
        return patientId;
    }

    public void setPatientId(Integer patientId) {
        this.patientId = patientId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(String dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public Integer getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(Integer phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

}
