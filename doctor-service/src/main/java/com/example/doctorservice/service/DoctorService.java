package com.medical.doctor.service;

import com.medical.doctor.dto.DoctorDTO;
import com.medical.doctor.model.Doctor;
import com.medical.doctor.repository.DoctorRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class DoctorService {

    private static final Logger logger = LoggerFactory.getLogger(DoctorService.class);

    @Autowired
    private DoctorRepository doctorRepository;

    /**
     * Lấy tất cả bác sĩ
     */
    public List<DoctorDTO> getAllDoctors() {
        logger.info("📋 Lấy tất cả bác sĩ");
        List<Doctor> doctors = doctorRepository.findAll();
        return doctors.stream()
                .map(DoctorDTO::fromEntity)
                .collect(Collectors.toList());
    }

    /**
     * Lấy bác sĩ theo ID
     */
    public DoctorDTO getDoctorById(Long id) {
        logger.info("🔍 Lấy bác sĩ với ID: {}", id);
        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy bác sĩ với ID: " + id));
        return DoctorDTO.fromEntity(doctor);
    }

    /**
     * Tạo mới bác sĩ
     */
    public DoctorDTO createDoctor(DoctorDTO doctorDTO) {
        logger.info("📝 Tạo mới bác sĩ: {}", doctorDTO.getName());

        // Kiểm tra email đã tồn tại
        if (doctorRepository.existsByEmail(doctorDTO.getEmail())) {
            throw new RuntimeException("Email đã được sử dụng: " + doctorDTO.getEmail());
        }

        // Convert DTO sang Entity và lưu
        Doctor doctor = doctorDTO.toEntity();
        doctor.setCreatedAt(LocalDateTime.now());
        doctor.setUpdatedAt(LocalDateTime.now());

        Doctor savedDoctor = doctorRepository.save(doctor);
        logger.info("✅ Đã tạo bác sĩ với ID: {}", savedDoctor.getId());

        return DoctorDTO.fromEntity(savedDoctor);
    }

    /**
     * Cập nhật bác sĩ
     */
    public DoctorDTO updateDoctor(Long id, DoctorDTO doctorDTO) {
        logger.info("✏️ Cập nhật bác sĩ với ID: {}", id);

        Doctor existingDoctor = doctorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy bác sĩ với ID: " + id));

        // Cập nhật thông tin
        existingDoctor.setName(doctorDTO.getName());
        existingDoctor.setSpecialization(doctorDTO.getSpecialization());
        existingDoctor.setExperienceYears(doctorDTO.getExperienceYears());
        existingDoctor.setEmail(doctorDTO.getEmail());
        existingDoctor.setStatus(doctorDTO.getStatus());
        existingDoctor.setUpdatedAt(LocalDateTime.now());

        Doctor updatedDoctor = doctorRepository.save(existingDoctor);
        logger.info("✅ Đã cập nhật bác sĩ với ID: {}", updatedDoctor.getId());

        return DoctorDTO.fromEntity(updatedDoctor);
    }

    /**
     * Xóa bác sĩ
     */
    public void deleteDoctor(Long id) {
        logger.info("🗑️ Xóa bác sĩ với ID: {}", id);

        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy bác sĩ với ID: " + id));

        doctorRepository.delete(doctor);
        logger.info("✅ Đã xóa bác sĩ với ID: {}", id);
    }

    /**
     * Tìm bác sĩ theo chuyên khoa
     */
    public List<DoctorDTO> getDoctorsBySpecialization(String specialization) {
        logger.info("🔍 Tìm bác sĩ theo chuyên khoa: {}", specialization);
        List<Doctor> doctors = doctorRepository.findBySpecialization(specialization);
        return doctors.stream()
                .map(DoctorDTO::fromEntity)
                .collect(Collectors.toList());
    }

    /**
     * Tìm bác sĩ theo tên
     */
    public List<DoctorDTO> getDoctorsByName(String name) {
        logger.info("🔍 Tìm bác sĩ theo tên: {}", name);
        List<Doctor> doctors = doctorRepository.findByNameContainingIgnoreCase(name);
        return doctors.stream()
                .map(DoctorDTO::fromEntity)
                .collect(Collectors.toList());
    }

    /**
     * Lấy bác sĩ đang làm việc
     */
    public List<DoctorDTO> getActiveDoctors() {
        logger.info("🔍 Lấy bác sĩ đang làm việc");
        List<Doctor> doctors = doctorRepository.findByStatusTrue();
        return doctors.stream()
                .map(DoctorDTO::fromEntity)
                .collect(Collectors.toList());
    }
}