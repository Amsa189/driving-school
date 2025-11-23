package com.school.drivingschool.service;

import com.school.drivingschool.model.DrivingSchool;
import com.school.drivingschool.repository.DrivingSchoolRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DrivingSchoolService {

    private final DrivingSchoolRepository drivingSchoolRepository;

    public List<DrivingSchool> getSchoolsByAreaAndPincode(String area, Integer pincode){
         if(pincode ==null || pincode==0){
             return drivingSchoolRepository.findByArea(area);
         }else {
             return drivingSchoolRepository.findByAreaAndPincode(area, pincode);
         }
    }

    public List<String> getAreas(){
        return drivingSchoolRepository.findAreas();
    }


}
