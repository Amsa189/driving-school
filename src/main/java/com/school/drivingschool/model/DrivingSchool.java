package com.school.drivingschool.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "driving_school", schema = "public")
@Data
public class DrivingSchool {

    @Id
    private Long id;

    @Column(name="school_name")
    private String schoolName;

    @Column(name="school_desc")
    private String schoolDesc;

    @Column(name="pincode")
    private int pincode;

    private String area;

    @Column(name="map_location")
    private String mapLocation;

}
