package com.example.internshalaAssignment.specification;

import com.example.internshalaAssignment.entity.Doctor;
import org.springframework.data.jpa.domain.Specification;

public class DoctorSpecification {

    public static Specification<Doctor> hasSpecialty(String specialty) {
        return (root, query, cb) -> {
            if (specialty == null || specialty.trim().isEmpty()) return null;
            return cb.like(cb.lower(root.get("specialty")), "%" + specialty.trim().toLowerCase() + "%");
        };
    }

    public static Specification<Doctor> hasLocation(String location) {
        return (root, query, cb) -> {
            if (location == null || location.trim().isEmpty()) return null;
            return cb.like(cb.lower(root.get("location")), "%" + location.trim().toLowerCase() + "%");
        };
    }

    public static Specification<Doctor> isAvailable(Boolean available) {
        return (root, query, cb) -> {
            if (available == null) return null;
            return cb.equal(root.get("isAvailableToday"), available);
        };
    }

    public static Specification<Doctor> hasGender(String gender) {
        return (root, query, cb) -> cb.equal(cb.lower(root.get("gender")), gender.toLowerCase());
    }

    public static Specification<Doctor> hasMinExperience(Integer minExp) {
        return (root, query, cb) -> cb.greaterThanOrEqualTo(root.get("experience"), minExp);
    }
}
