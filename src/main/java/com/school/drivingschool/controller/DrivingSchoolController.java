package com.school.drivingschool.controller;

import com.school.drivingschool.model.DrivingSchool;
import com.school.drivingschool.service.DrivingSchoolService;
import jakarta.annotation.Nullable;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class DrivingSchoolController {

    private final DrivingSchoolService drivingSchoolService;

    @GetMapping("/driving-schools")
    public List<DrivingSchool> getSchoolsByAreaAndPincode(@RequestParam String area, @Nullable @RequestParam Integer pincode){
        System.out.println("coming here "+ area +" "+ pincode);
        List<DrivingSchool> schoolList = drivingSchoolService.getSchoolsByAreaAndPincode(area, pincode);
        System.out.println(schoolList.toString());
        return schoolList;
    }

    @GetMapping("/driving-schools/area")
    public List<String> getAreas(){
        List<String> areas = drivingSchoolService.getAreas();
        System.out.println(areas);
        return areas;
    }

    @GetMapping("/driving-schools/pincode")
    public List<String> getPincode(){
        List<String> areas = drivingSchoolService.getAreas();
        System.out.println(areas);
        return areas;
    }

}
