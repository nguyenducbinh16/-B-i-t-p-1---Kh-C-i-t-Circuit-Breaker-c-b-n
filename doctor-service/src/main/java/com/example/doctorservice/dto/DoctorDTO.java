package com.medical.doctor.dto;

import com.medical.doctor.model.Doctor;

public class DoctorDTO {
    private Long id;
    private String name;
    private String specialization;
    private Integer experienceYears;
    private String email;
    private Boolean status;

    // Constructors
    public DoctorDTO() {}

    public DoctorDTO(Long id, String name, String specialization,
                     Integer experienceYears, String email, Boolean status) {
        this.id = id;
        this.name = name;
        this.specialization = specialization;
        this.experienceYears = experienceYears;
        this.email = email;
        this.status = status;
    }

    // Convert từ Entity sang DTO
    public static DoctorDTO fromEntity(Doctor doctor) {
        if (doctor == null) {
            return null;
        }
        return new DoctorDTO(
                doctor.getId(),
                doctor.getName(),
                doctor.getSpecialization(),
                doctor.getExperienceYears(),
                doctor.getEmail(),
                doctor.getStatus()
        );
    }

    // Convert từ DTO sang Entity
    public Doctor toEntity() {
        return new Doctor(
                this.name,
                this.specialization,
                this.experienceYears,
                this.email,
                this.status
        );
    }

    // GETTERS và SETTERS
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public Integer getExperienceYears() {
        return experienceYears;
    }

    public void setExperienceYears(Integer experienceYears) {
        this.experienceYears = experienceYears;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Boolean getStatus() {
        return status;
    }

    public void setStatus(Boolean status) {
        this.status = status;
    }
}