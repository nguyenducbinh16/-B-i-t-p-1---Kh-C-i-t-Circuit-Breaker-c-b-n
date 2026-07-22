package com.example.appointmentservice.controller;

import com.example.appointmentservice.dto.AppointmentRequest;
import com.example.appointmentservice.dto.AppointmentResponse;
import com.example.appointmentservice.service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {

    @Autowired
    private AppointmentService appointmentService;

    @PostMapping("/create")
    public ResponseEntity<?> createAppointment(@RequestBody AppointmentRequest request) {
        Long doctorId = request.getDoctorId();

        // Kiểm tra lịch trực của bác sĩ
        String scheduleStatus = appointmentService.checkDoctorSchedule(doctorId);

        // Nếu scheduleStatus chứa "unavailable" nghĩa là Circuit Breaker đang mở
        if (scheduleStatus != null && scheduleStatus.contains("unavailable")) {
            return ResponseEntity.status(503)
                    .body(new AppointmentResponse("FAILED",
                            "Cannot create appointment: Doctor service is temporarily unavailable"));
        }

        // Xử lý tạo lịch hẹn thành công
        return ResponseEntity.ok(new AppointmentResponse("SUCCESS",
                "Appointment created successfully. Doctor schedule: " + scheduleStatus));
    }
}