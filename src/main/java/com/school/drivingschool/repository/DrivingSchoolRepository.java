package com.school.drivingschool.repository;

import com.school.drivingschool.model.DrivingSchool;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DrivingSchoolRepository extends JpaRepository<DrivingSchool, Long> {

    List<DrivingSchool> findByArea(String area);

    @Query("select distinct d.area from DrivingSchool d")
    List<String> findAreas();


    List<DrivingSchool> findByAreaAndPincode(String area, int pincode);

}
