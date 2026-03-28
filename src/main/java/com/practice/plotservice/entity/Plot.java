package com.practice.plotservice.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Plot {
    @Id
    private String id;

    @Column(length = 30)
    private String area;

    @Column(length = 100)
    private String colonyName;

    @Column(length = 100)
    private String cityName;

    private int pincode;

    private String datetime;

    private String employeeId;
}
