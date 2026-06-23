package com.se.app.healthharbor.dao;

import java.util.List;

import com.se.app.healthharbor.model.Doctor;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DoctorRepository extends CrudRepository<Doctor,Long> {
    
    @Query(value = "select * from doctordb", nativeQuery = true)
    List<Doctor> findByUsername();

    @Query(value = "select * from doctordb where specialization = :specialization and supports_covid19 = :supportsCovid19", nativeQuery = true)
    List<Doctor> findAllDoctorIdsByFilter(String specialization, Boolean supportsCovid19);

    @Query(value = "select * from doctordb where specialization = :specialization and supports_covid19 = :supportsCovid19 " +
                    "and (first_name LIKE %:keyword% OR last_name LIKE %:keyword% OR city LIKE %:keyword% OR country LIKE %:keyword%)", nativeQuery = true)
    List<Doctor> findAllDoctorIdsByFilters(String keyword, String specialization, Boolean supportsCovid19);


    @Query(value = "select * from doctordb where (lower(first_name) LIKE %:keyword% OR lower(last_name) " +
            "LIKE %:keyword% OR lower(city) LIKE %:keyword% OR lower(country) LIKE %:keyword%)", nativeQuery = true)
    List<Doctor> findAllDoctorsByKeyword(String keyword);

}