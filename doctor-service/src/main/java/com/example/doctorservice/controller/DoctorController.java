package com.medical.doctor.controller;

import com.medical.doctor.dto.DoctorDTO;
import com.medical.doctor.service.DoctorService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/doctors")
public class DoctorController {

    private static final Logger logger = LoggerFactory.getLogger(DoctorController.class);

    @Autowired
    private DoctorService doctorService;

    @Value("${server.port}")
    private String serverPort;

    /**
     * GET: Lấy tất cả bác sĩ (Yêu cầu bài tập)
     * Trả về: id, name, specialization
     */
    @GetMapping
    public ResponseEntity<List<DoctorDTO>> getAllDoctors() {
        logger.info("📋 [PORT: {}] GET /api/v1/doctors - Lấy tất cả bác sĩ", serverPort);
        List<DoctorDTO> doctors = doctorService.getAllDoctors();
        logger.info("✅ Trả về {} bác sĩ", doctors.size());
        return ResponseEntity.ok(doctors);
    }

    /**
     * GET: Lấy bác sĩ theo ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<DoctorDTO> getDoctorById(@PathVariable Long id) {
        logger.info("🔍 [PORT: {}] GET /api/v1/doctors/{} - Lấy bác sĩ theo ID", serverPort, id);
        DoctorDTO doctor = doctorService.getDoctorById(id);
        return ResponseEntity.ok(doctor);
    }

    /**
     * POST: Tạo mới bác sĩ
     */
    @PostMapping
    public ResponseEntity<DoctorDTO> createDoctor(@RequestBody DoctorDTO doctorDTO) {
        logger.info("📝 [PORT: {}] POST /api/v1/doctors - Tạo mới bác sĩ", serverPort);
        logger.info("   Doctor details: {} - {} - {} năm kinh nghiệm",
                doctorDTO.getName(), doctorDTO.getSpecialization(), doctorDTO.getExperienceYears());

        DoctorDTO createdDoctor = doctorService.createDoctor(doctorDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdDoctor);
    }

    /**
     * PUT: Cập nhật bác sĩ
     */
    @PutMapping("/{id}")
    public ResponseEntity<DoctorDTO> updateDoctor(@PathVariable Long id, @RequestBody DoctorDTO doctorDTO) {
        logger.info("✏️ [PORT: {}] PUT /api/v1/doctors/{} - Cập nhật bác sĩ", serverPort, id);
        DoctorDTO updatedDoctor = doctorService.updateDoctor(id, doctorDTO);
        return ResponseEntity.ok(updatedDoctor);
    }

    /**
     * DELETE: Xóa bác sĩ
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDoctor(@PathVariable Long id) {
        logger.info("🗑️ [PORT: {}] DELETE /api/v1/doctors/{} - Xóa bác sĩ", serverPort, id);
        doctorService.deleteDoctor(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * GET: Tìm bác sĩ theo chuyên khoa
     */
    @GetMapping("/search/specialization")
    public ResponseEntity<List<DoctorDTO>> searchBySpecialization(@RequestParam String specialization) {
        logger.info("🔍 [PORT: {}] GET /api/v1/doctors/search/specialization?specialization={}",
                serverPort, specialization);
        List<DoctorDTO> doctors = doctorService.getDoctorsBySpecialization(specialization);
        return ResponseEntity.ok(doctors);
    }

    /**
     * GET: Tìm bác sĩ theo tên
     */
    @GetMapping("/search/name")
    public ResponseEntity<List<DoctorDTO>> searchByName(@RequestParam String name) {
        logger.info("🔍 [PORT: {}] GET /api/v1/doctors/search/name?name={}", serverPort, name);
        List<DoctorDTO> doctors = doctorService.getDoctorsByName(name);
        return ResponseEntity.ok(doctors);
    }

    /**
     * GET: Lấy bác sĩ đang làm việc
     */
    @GetMapping("/active")
    public ResponseEntity<List<DoctorDTO>> getActiveDoctors() {
        logger.info("🔍 [PORT: {}] GET /api/v1/doctors/active - Lấy bác sĩ đang làm việc", serverPort);
        List<DoctorDTO> doctors = doctorService.getActiveDoctors();
        return ResponseEntity.ok(doctors);
    }
}