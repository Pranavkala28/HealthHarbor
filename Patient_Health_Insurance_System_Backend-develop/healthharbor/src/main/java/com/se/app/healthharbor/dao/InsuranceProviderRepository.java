package com.se.app.healthharbor.dao;

import com.se.app.healthharbor.model.Doctor;
import com.se.app.healthharbor.model.InsuranceProvider;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

import java.util.List;

import com.se.app.healthharbor.model.Doctor;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InsuranceProviderRepository extends CrudRepository<InsuranceProvider,Long> {

    @Query(value = "select * from insurancedb where (lower(first_name) LIKE %:keyword% OR lower(last_name) " +
            "LIKE %:keyword% OR lower(city) LIKE %:keyword% OR lower(country) LIKE %:keyword%)", nativeQuery = true)
    List<InsuranceProvider> findAllInsuranceProvidersByKeyword(String keyword);

}