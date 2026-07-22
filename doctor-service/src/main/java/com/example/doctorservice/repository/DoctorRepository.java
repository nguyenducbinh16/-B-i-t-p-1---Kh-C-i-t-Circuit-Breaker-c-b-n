package com.medical.doctor.repository;

import com.medical.doctor.model.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DoctorRepository extends JpaRepository<Doctor, Long> {

    // Tìm bác sĩ theo chuyên khoa
    List<Doctor> findBySpecialization(String specialization);

    // Tìm bác sĩ theo tên (gần đúng)
    List<Doctor> findByNameContainingIgnoreCase(String name);

    // Tìm bác sĩ theo email
    Optional<Doctor> findByEmail(String email);

    // Tìm bác sĩ đang làm việc
    List<Doctor> findByStatusTrue();

    // Tìm bác sĩ nghỉ phép
    List<Doctor> findByStatusFalse();

    // Tìm bác sĩ theo chuyên khoa và trạng thái làm việc
    List<Doctor> findBySpecializationAndStatusTrue(String specialization);

    // Kiểm tra email đã tồn tại
    boolean existsByEmail(String email);
}