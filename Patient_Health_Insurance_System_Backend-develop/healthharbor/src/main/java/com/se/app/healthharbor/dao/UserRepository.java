package com.se.app.healthharbor.dao;

import java.util.List;

import com.se.app.healthharbor.model.User;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends CrudRepository<User,Long> {

    @Query(value = "select * from userdb where username=:username", nativeQuery = true)
    User findByUsername(String username);

    @Query(value = "select * from userdb where doctor_id in :doctorIds", nativeQuery = true)
    List<User> findByDoctorIds(List<Integer> doctorIds);
}
