package com.se.app.healthharbor.dao;

import com.se.app.healthharbor.model.Appointment;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AppointmentRepository extends CrudRepository<Appointment,Long> {
    


}
