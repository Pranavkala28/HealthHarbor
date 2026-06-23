package com.se.app.healthharbor.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "doctordb")
public class Doctor {

    @Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="doctor_id") private Integer doctorId;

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
     * Doctor specific fields
     */
    @Column(name="specialization") private String specialization;
    @Column(name="license_num") private String licenseNumber;
    @Column(name="supports_covid19") private Boolean supportsCovid19;

    public Doctor() {}

    /**
     * Getters and setters
     */

    public Integer getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(Integer doctorId) {
        this.doctorId = doctorId;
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

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }

    public void setLicenseNumber(String licenseNumber) {
        this.licenseNumber = licenseNumber;
    }

    public Boolean getSupportsCovid19() {
        return supportsCovid19;
    }

    public void setSupportsCovid19(Boolean supportsCovid19) {
        this.supportsCovid19 = supportsCovid19;
    }

    @Override
    public String toString() {
        return "Doctor{" +
                "doctorId=" + doctorId +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", gender='" + gender + '\'' +
                ", dateOfBirth='" + dateOfBirth + '\'' +
                ", phoneNumber=" + phoneNumber +
                ", city='" + city + '\'' +
                ", country='" + country + '\'' +
                ", specialization='" + specialization + '\'' +
                ", licenseNumber='" + licenseNumber + '\'' +
                ", supportsCovid19=" + supportsCovid19 +
                '}';
    }
}
