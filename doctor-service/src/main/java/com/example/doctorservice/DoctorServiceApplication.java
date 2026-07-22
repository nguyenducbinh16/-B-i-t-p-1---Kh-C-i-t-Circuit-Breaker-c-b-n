package com.medical.doctor;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;  // 👈 THÊM IMPORT

@SpringBootApplication
@EnableDiscoveryClient  // 👈 THÊM ANNOTATION NÀY
public class DoctorServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(DoctorServiceApplication.class, args);

        System.out.println("========================================");
        System.out.println("🏥 DOCTOR SERVICE");
        System.out.println("✅ Đã khởi động thành công!");
        System.out.println("📌 Port: 8082");
        System.out.println("========================================");
        System.out.println("📋 API Endpoints:");
        System.out.println("  ✅ GET    /api/v1/doctors");
        System.out.println("  ✅ GET    /api/v1/doctors/{id}");
        System.out.println("  ✅ POST   /api/v1/doctors");
        System.out.println("  ✅ PUT    /api/v1/doctors/{id}");
        System.out.println("  ✅ DELETE /api/v1/doctors/{id}");
        System.out.println("  ✅ GET    /api/v1/doctors/active");
        System.out.println("========================================");
    }
}