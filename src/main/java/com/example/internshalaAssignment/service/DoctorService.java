package com.example.internshalaAssignment.service;

import com.example.internshalaAssignment.dto.DoctorDto;
import com.example.internshalaAssignment.entity.Doctor;
import com.example.internshalaAssignment.repository.DoctorRepository;
import com.example.internshalaAssignment.specification.DoctorSpecification;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DoctorService {

    private final DoctorRepository doctorRepository;

    public List<DoctorDto> getAllDoctors() {
        return doctorRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public List<DoctorDto> searchDoctors(String location, String specialty, Boolean available,String gender,
                                         Integer minExperience, String sortBy, String order) {
        // Build specification without deprecated `where`
        Specification<Doctor> spec = DoctorSpecification.hasLocation(location)
                .and(DoctorSpecification.hasSpecialty(specialty));

        if (available != null) {
            spec = spec.and(DoctorSpecification.isAvailable(available));
        }

        if (gender != null && !gender.isBlank()){
            spec = spec.and(DoctorSpecification.hasGender(gender));
        }

        if (minExperience != null){
            spec = spec.and(DoctorSpecification.hasMinExperience(minExperience));
        }

        // Default to "name" if sortBy is null/blank
        String sortField = (sortBy != null && !sortBy.isBlank()) ? sortBy : "name";

        // Default to DESC if order is invalid or null
        Sort.Direction direction = "asc".equalsIgnoreCase(order) ? Sort.Direction.ASC : Sort.Direction.DESC;

        Sort sort = Sort.by(direction, sortField);

        return doctorRepository.findAll(spec, sort)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    private DoctorDto mapToDTO(Doctor doctor) {
        return DoctorDto.builder()
                .id(doctor.getId())
                .name(doctor.getName())
                .specialty(doctor.getSpecialty())
                .gender(doctor.getGender())
                .experience(doctor.getExperience())
                .location(doctor.getLocation())
                .consultationFee(doctor.getConsultationFee())
                .rating(doctor.getRating())
                .patientStories(doctor.getPatientStories())
                .isAvailableToday(doctor.isAvailableToday())
                .build();
    }
}
