package com.example.internshalaAssignment.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DoctorDto {

    private Long id;
    private String name;
    private String specialty;
    private String gender;
    private int experience;
    private String location;
    private int consultationFee;
    private int rating;
    private int patientStories;
    private boolean isAvailableToday;
}
