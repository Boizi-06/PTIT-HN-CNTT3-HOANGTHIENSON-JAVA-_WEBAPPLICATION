package Bai_05.model;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class SystemConfig {

    // Gán giá trị mặc định trực tiếp thông qua Annotation @Value
    @Value("Cyber Center - Chi nhánh Trung Tâm")
    private String branchName;

    @Value("07:00 - 23:00")
    private String openingHour;

    // Hàm hiển thị thông tin để test
    public void printConfigInfo() {
        System.out.println("=== CẤU HÌNH HỆ THỐNG ===");
        System.out.println("Tên chi nhánh: " + branchName);
        System.out.println("Giờ hoạt động: " + openingHour);
        System.out.println("=========================");
    }
}