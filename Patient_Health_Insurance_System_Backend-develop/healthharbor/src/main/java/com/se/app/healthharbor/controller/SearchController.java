package com.se.app.healthharbor.controller;

import java.util.List;
import java.util.stream.Collectors;

import com.mysql.cj.util.StringUtils;
import com.se.app.healthharbor.dao.DoctorRepository;
import com.se.app.healthharbor.dao.InsuranceProviderRepository;
import com.se.app.healthharbor.model.InsuranceProvider;
import com.se.app.healthharbor.request.search.DoctorSearchRequest;
import com.se.app.healthharbor.model.Doctor;

import com.se.app.healthharbor.request.search.InsuranceProviderRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@CrossOrigin
@RequestMapping("/search")
public class SearchController {

    @Autowired private DoctorRepository doctorRepository;
    @Autowired private InsuranceProviderRepository insuranceProviderRepository;

    @GetMapping("/all-doctors")
    public Iterable<Doctor> getAllDoctors() {
        System.out.println("Getting all doctors");
        Iterable<Doctor> doctors = doctorRepository.findAll();
        
        System.out.println(doctors);
        return doctors;
    }

    @PostMapping("/search-doctors")
    public ResponseEntity<?> getDoctorsByFilter(@RequestBody DoctorSearchRequest doctorSearchRequest) {
        try {
            System.out.println("Getting all insurance providers by filter" + doctorSearchRequest);
            List<Doctor> doctors;

            String keywords = doctorSearchRequest.getKeywords();
            if (StringUtils.isNullOrEmpty(keywords)) {
                doctors = (List<Doctor>) doctorRepository.findAll();
            } else {
                doctors = doctorRepository.findAllDoctorsByKeyword(keywords.toLowerCase());
            }

            if (doctors.isEmpty()) {
                return ResponseEntity.notFound().build();
            }

            String specialization = doctorSearchRequest.getSpecialization();
            Boolean supportsCovid19 = doctorSearchRequest.getSupportsCovid19();
            System.out.println(doctors);
            List<Doctor> filteredDoctors = doctors.stream()
                    .filter(doctor -> (specialization == null) || specialization != null && specialization.equalsIgnoreCase(doctor.getSpecialization()))
                    .filter(doctor -> (supportsCovid19 == null) || supportsCovid19 != null && doctor.getSupportsCovid19() == supportsCovid19)
                    .collect(Collectors.toList());

            if (filteredDoctors.isEmpty()) {
                return ResponseEntity.notFound().build();
            }
            return new ResponseEntity<>(filteredDoctors, HttpStatus.OK);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Internal Server Error");
        }
    }

    @PostMapping("/search-insurance-providers")
    public ResponseEntity<?> getInsuranceProvidersByFilter(@RequestBody InsuranceProviderRequest insuranceProviderRequest) {
        try {
            System.out.println("Getting all insurance providers by filter" + insuranceProviderRequest);
            List<InsuranceProvider> insuranceProviders;

            String keywords = insuranceProviderRequest.getKeywords();
            if (StringUtils.isNullOrEmpty(keywords)) {
                insuranceProviders = (List<InsuranceProvider>) insuranceProviderRepository.findAll();
            } else {
                insuranceProviders = insuranceProviderRepository.findAllInsuranceProvidersByKeyword(keywords.toLowerCase());
            }

            if (insuranceProviders.isEmpty()) {
                return ResponseEntity.notFound().build();
            }

            return new ResponseEntity<>(insuranceProviders, HttpStatus.OK);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Internal Server Error");
        }
    }
}