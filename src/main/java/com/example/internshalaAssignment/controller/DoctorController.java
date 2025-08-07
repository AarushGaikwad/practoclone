package com.example.internshalaAssignment.controller;

import com.example.internshalaAssignment.dto.DoctorDto;
import com.example.internshalaAssignment.service.DoctorService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/doctor")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class DoctorController {

    private final DoctorService doctorService;

    @GetMapping
    public List<DoctorDto> getAllDoctors(){
        return doctorService.getAllDoctors();
    }

    @GetMapping("/search")
    public List<DoctorDto> searchDoctors(
            @RequestParam String location,
            @RequestParam String specialty,
            @RequestParam(required = false) Boolean available,
            @RequestParam(required = false) String gender,
            @RequestParam(required = false) Integer minExperience,
            @RequestParam(defaultValue = "rating") String sortBy,
            @RequestParam(defaultValue = "desc") String order
    ) {
        return doctorService.searchDoctors(location, specialty, available, gender, minExperience, sortBy, order);
    }

}
